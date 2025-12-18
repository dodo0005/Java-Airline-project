package com.example.airline.service;
	import com.example.airline.repository.UserRepository; 
	import com.example.airline.model.Users;              
	import org.springframework.stereotype.Service;  
	import java.util.List;
	@Service
	public class UserService {

		    private final UserRepository repository;

		    public UserService(UserRepository repository) {
		        this.repository = repository;
		    }

		    public List<Users> getAllUsers() {
		        return repository.findAll();
		    }

		    public Users createUser(Users users) {  
		        return repository.save(users);              
		    }

		    public void deleteUser(Long id) {
		        repository.deleteById(id);
		    }
		    public Users getUserById(Long id) {
		        return repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Users not found with id " + id));
		    }
		    public Users updateUser(Long id, Users user) {
		        Users existingUser = repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Users not found with id " + id));

		        // Update fields
		        existingUser.setFirstName(user.getFirstName());
		        existingUser.setLastName(user.getLastName());
		        existingUser.setAddress(user.getAddress());
		        existingUser.setEmail(user.getEmail());
		        existingUser.setPhone(user.getPhone());
		        existingUser.setBirthDate(user.getBirthDate());

		        return repository.save(existingUser);
		    }

		    
		}

