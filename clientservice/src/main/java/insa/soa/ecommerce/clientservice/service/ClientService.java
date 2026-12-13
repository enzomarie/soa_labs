package insa.soa.ecommerce.clientservice.service;


import insa.soa.ecommerce.clientservice.model.*;
import insa.soa.ecommerce.clientservice.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientDatabase clientDatabase;

    public ClientService(ClientDatabase database) {
        this.clientDatabase = database;
    }

    public List<Client> findAll() {
        return clientDatabase.findAll();
    }

    public Client findById(Integer id) {
        return clientDatabase.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));
    }

    public Client create(Client client) {
        return clientDatabase.save(client);
    }

    public void updateClient(Integer id, Client updated) {
        Client client = findById(id);
        client.setName(updated.getName());
        client.setEmail(updated.getEmail());
        clientDatabase.save(client);
    }

    public void deleteClient(Integer id) {
        clientDatabase.deleteById(id);
    }	
}
