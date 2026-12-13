package insa.soa.ecommerce.clientservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import insa.soa.ecommerce.clientservice.model.*;

public interface ClientDatabase extends JpaRepository<Client, Integer>{

}
