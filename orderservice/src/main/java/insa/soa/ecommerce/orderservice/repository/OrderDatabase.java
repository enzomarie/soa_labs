package insa.soa.ecommerce.orderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import insa.soa.ecommerce.orderservice.model.*;

public interface OrderDatabase extends JpaRepository<Order, Integer> {

}
