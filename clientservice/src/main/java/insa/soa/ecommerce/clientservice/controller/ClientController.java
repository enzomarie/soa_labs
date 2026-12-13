package insa.soa.ecommerce.clientservice.controller;

import insa.soa.ecommerce.clientservice.model.Client;
import insa.soa.ecommerce.clientservice.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Client> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Client getById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    public Client create(@RequestBody Client client) {
        return service.create(client);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Integer id, @RequestBody Client client) {
        service.updateClient(id, client);
        return "Client bien update";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteClient(id);
        return "Le client à bien été supprimé de la base de donnée"; 
    }
}