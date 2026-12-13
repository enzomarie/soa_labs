package insa.soa.ecommerce.orderservice.model;

import jakarta.persistence.*;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ref;

    private Integer idClient;
    private String status; // COMMANDING, FINISHED, PENDING_SUPPLY, VALID, DELIVERY

    @ElementCollection
    private Map<Integer, Integer> caddie = new HashMap<>();

    private float finalPrice;

    public Order() {
        this.status = "COMMANDING";
    }

    public Order(Integer idClient) {
        this.idClient = idClient;
        this.status = "COMMANDING";
        this.finalPrice = 0;
    }

    public Integer getRef() { return ref; }
    public void setRef(Integer ref) { this.ref = ref; }

    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Map<Integer, Integer> getCaddie() { return caddie; }
    public void setCaddie(Map<Integer, Integer> caddie) { this.caddie = caddie; }

    public float getFinalPrice() { return finalPrice; }
    public void setFinalPrice(float finalPrice) { this.finalPrice = finalPrice; }

    public void addItem(int itemId, int quantity) {
        int current = this.caddie.getOrDefault(itemId, 0);
        this.caddie.put(itemId, current + quantity);
    }

    public void deleteItem(int itemId) {
        this.caddie.remove(itemId);
    }
}