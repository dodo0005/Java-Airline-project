	package com.example.airline.controller;

	import com.example.airline.model.Users;
	import com.example.airline.service.UserService;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

		@RestController
		@RequestMapping("/api/Users")
		public class UserController {

		    private final UserService userService;

		    public UserController(UserService userService) {
		        this.userService = userService;
		    }

		    @GetMapping
		    public List<Users> getAllUsers() {
		        return userService.getAllUsers();
		    }

		    @GetMapping("/{id}")
		    public ResponseEntity<Users> getUserById(@PathVariable Long id) {
		        return ResponseEntity.ok(userService.getUserById(id));
		    }

		    @PostMapping
		    public ResponseEntity<Users> createUser(@RequestBody Users user) {
		        Users createdUser = userService.createUser(user);
		        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
		    }
		    @PutMapping("/{id}")
		    public ResponseEntity<Users> updateUser(
		            @PathVariable Long id,
		            @RequestBody Users user
		    ) {
		        Users updatedUser = userService.updateUser(id, user);
		        return ResponseEntity.ok(updatedUser);
		    }

		    @DeleteMapping("/{id}")
		    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		        userService.deleteUser(id);
		        return ResponseEntity.noContent().build();
		    }
		}

