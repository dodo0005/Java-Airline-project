
package com.example.airline.controller;

	import com.example.airline.model.Clients;
	import com.example.airline.service.ClientService;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

	@RestController
	@RequestMapping("/api/Clients")
	public class ClientController {

	    private final ClientService clientService;

	    public ClientController(ClientService clientService) {
	        this.clientService = clientService;
	    }

	    @GetMapping
	    public List<Clients> getAllClients() {
	        return clientService.getAllClients();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Clients> getClientsById(@PathVariable Long id) {
	        return ResponseEntity.ok(clientService.getClientById(id));
	    }

	    @PostMapping
	    public ResponseEntity<Clients> createClient(@RequestBody Clients clients) {
	        Clients createdClient = clientService.createClient(clients);
	        return new ResponseEntity<>(createdClient, HttpStatus.CREATED);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
	        clientService.deleteClient(id);
	        return ResponseEntity.noContent().build();
	    }
	    @PutMapping("/{id}")
	    public ResponseEntity<Clients> updateClient(
	            @PathVariable Long id,
	            @RequestBody Clients client
	    ) {
	        Clients updated = clientService.updateClient(id, client); // call the injected service
	        return ResponseEntity.ok(updated);
	    }


	}

