package insa.soa.ecommerce.orderservice.controller;

import insa.soa.ecommerce.orderservice.model.Order;
import insa.soa.ecommerce.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> getAll() {
        return service.findAll();
    }

    @PostMapping
    public String create(@RequestBody Order order) {
        return service.createOrder(order);
    }

    @PostMapping("/{orderId}/items")
    public String addItem(@PathVariable Integer orderId,
                          @RequestParam Integer itemId,
                          @RequestParam int quantity) {
        return service.addItem(orderId, itemId, quantity);
    }
    
    @PostMapping("/{orderId}/validate")
    public String validate(@PathVariable Integer orderId) {
        return service.validCaddie(orderId);
    }
}	