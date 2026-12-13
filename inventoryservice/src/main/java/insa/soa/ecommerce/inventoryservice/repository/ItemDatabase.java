package insa.soa.ecommerce.inventoryservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import insa.soa.ecommerce.inventoryservice.model.*;

public interface ItemDatabase extends JpaRepository<Item, Integer> {

}
