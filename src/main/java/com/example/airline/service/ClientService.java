package com.example.airline.service;
import com.example.airline.repository.ClientRepository; 
import com.example.airline.model.Clients;              
import org.springframework.stereotype.Service;  
import java.util.List;
@Service
public class ClientService {

	    private final ClientRepository repository;

	    public ClientService(ClientRepository repository) {
	        this.repository = repository;
	    }

	    public List<Clients> getAllClients() {
	        return repository.findAll();
	    }

	    public Clients createClient(Clients clients) {  
	        return repository.save(clients);              
	    }

	    public void deleteClient(Long id) {
	        repository.deleteById(id);
	    }
	    
	    public Clients getClientById(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Client not found with id " + id));
	    }
	    public Clients updateClient(Long id, Clients client) {
	        Clients existing = repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Client not found with id " + id));

	        // Update inherited Users fields
	        existing.setFirstName(client.getFirstName());
	        existing.setLastName(client.getLastName());
	        existing.setAddress(client.getAddress());
	        existing.setEmail(client.getEmail());
	        existing.setPhone(client.getPhone());
	        existing.setBirthDate(client.getBirthDate());

	        // Update Clients-specific field
	        existing.setNumPassport(client.getNumPassport());

	        return repository.save(existing);
	    }

	}

