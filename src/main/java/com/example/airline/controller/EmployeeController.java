

	package com.example.airline.controller;

	import com.example.airline.model.Employees;
	import com.example.airline.service.EmployeeService;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

	@RestController
	@RequestMapping("/api/Employees")
	public class EmployeeController {

	    private final EmployeeService employeeService;

	    public EmployeeController(EmployeeService employeeService) {
	        this.employeeService = employeeService;
	    }

	    @GetMapping
	    public List<Employees> getAllEmployees() {
	        return employeeService.getAllEmployees();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Employees> getEmployeesById(@PathVariable Long id) {
	        return ResponseEntity.ok(employeeService.getEmployeeById(id));
	    }

	    @PostMapping
	    public ResponseEntity<Employees> createEmployee(@RequestBody Employees employee) {
	        Employees createdEmployee = employeeService.createEmployee(employee);
	        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
	        employeeService.deleteEmployee(id);
	        return ResponseEntity.noContent().build();
	    }
	    @PutMapping("/{id}")
	    public ResponseEntity<Employees> updateEmployee(
	            @PathVariable Long id,
	            @RequestBody Employees employee
	    ) {
	        Employees updated = employeeService.updateEmployee(id, employee);
	        return ResponseEntity.ok(updated);
	    }


	}

