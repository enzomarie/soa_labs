package insa.soa.ecommerce.orderservice.service;

import insa.soa.ecommerce.orderservice.model.Order;
import insa.soa.ecommerce.orderservice.repository.OrderDatabase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OrderService {

    private final OrderDatabase repository;
    private final RestClient restClient;;

    @Value("${inventory.service.url}")
    private String inventoryServiceUrl;
    
    public OrderService(OrderDatabase repository, RestClient.Builder loadBalancedRestClientBuilder) {
        this.repository = repository;
        this.restClient = loadBalancedRestClientBuilder
                .baseUrl("http://inventory-service")
                .build();
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public List<Order> findByClientId(Integer clientId) {
        return repository.findAll().stream()
                .filter(o -> clientId.equals(o.getIdClient()))
                .toList();
    }

    public String createOrder(Order order) {
        if (order.getStatus() == null) {
            order.setStatus("COMMANDING");
        }
        repository.save(order);
        return "Commande créée avec succès !";
    }

    public String addItem(Integer orderId, Integer itemId, int quantity) {
        Order order = getOrderOrThrow(orderId);
        if (!"COMMANDING".equals(order.getStatus())) {
            return "Impossible d'ajouter : commande pas en cours (status = " + order.getStatus() + ")";
        }
        order.addItem(itemId, quantity);
        repository.save(order);
        return "Article ajouté au panier.";
    }
    
    public String validCaddie(Integer orderId) {
        Order order = getOrderOrThrow(orderId);
        
        for (var entry : order.getCaddie().entrySet()) {
            Boolean ok = restClient.get()
                    .uri("http://inventoryservice/inventory/check?itemId={itemId}&qty={qty}", entry.getKey(), entry.getValue())
                    .retrieve()
                    .body(Boolean.class);
            if (ok == null || !ok) {
                order.setStatus("PENDING");
                repository.save(order);
                return "Stock insuffisant, commande mise en attente (PENDING_SUPPLY).";
            }
        }

        order.setStatus("FINISHED");
        repository.save(order);
        
        String ret = "Panier validé et commande passée à FINISHED.\nLe prix final est" + order.getFinalPrice();
        return ret;
    }

    public String putValidState(Integer orderId) {
        Order order = getOrderOrThrow(orderId);
        order.setStatus("VALID");
        repository.save(order);
        return "Commande passée en VALID.";
    }

    public String startDelevery(Integer orderId) {
        Order order = getOrderOrThrow(orderId);
        order.setStatus("DELIVERY");
        repository.save(order);
        return "Commande passée en DELIVERY.";
    }

    public String stopOrder(Integer orderId) {
        Order order = getOrderOrThrow(orderId);
        if ("DELIVERY".equals(order.getStatus())) {
            return "Impossible de repasser en COMMANDING après DELIVERY.";
        }
        order.setStatus("COMMANDING");
        repository.save(order);
        return "Commande remise en COMMANDING.";
    }

    public void deleteOrder(Integer id) {
        repository.deleteById(id);
    }

    private Order getOrderOrThrow(Integer orderId) {
        return repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Commande introuvable : " + orderId));
    }
}