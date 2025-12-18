package com.example.airline.repository;

import com.example.airline.model.Clients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Clients, Long> {
	Optional<Clients> findByNumPassport(String numPassport);

}
