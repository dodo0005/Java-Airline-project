package com.example.airline.service;
	import com.example.airline.repository.EmployeeRepository; 
	import com.example.airline.model.Employees;              
	import org.springframework.stereotype.Service;  
	import java.util.List;
	@Service
	public class EmployeeService {

		    private final EmployeeRepository repository;

		    public EmployeeService(EmployeeRepository repository) {
		        this.repository = repository;
		    }

		    public List<Employees> getAllEmployees() {
		        return repository.findAll();
		    }

		    public Employees createEmployee(Employees employees) {  
		        return repository.save(employees);              
		    }

		    public void deleteEmployee(Long id) {
		        repository.deleteById(id);
		    }
		    
		    public Employees getEmployeeById(Long id) {
		        return repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
		    }
		    public Employees updateEmployee(Long id, Employees employee) {
		        Employees existing = repository.findById(id)
		                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));

		        // Update inherited Users fields
		        existing.setFirstName(employee.getFirstName());
		        existing.setLastName(employee.getLastName());
		        existing.setAddress(employee.getAddress());
		        existing.setEmail(employee.getEmail());
		        existing.setPhone(employee.getPhone());
		        existing.setBirthDate(employee.getBirthDate());

		        // Update Employees-specific fields
		        existing.setNumEmp(employee.getNumEmp());
		        existing.setProfession(employee.getProfession());
		        existing.setTitle(employee.getTitle());

		        return repository.save(existing);
		    }

		}


