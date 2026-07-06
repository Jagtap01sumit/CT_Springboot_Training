package com.citiustech.payroll.controller;
import com.citiustech.payroll.model.Employee;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.citiustech.payroll.Repository.EmployeeRepository;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getAllEmployeeDetails(){
		List<Employee> employees =(List<Employee>)employeeRepository.findAll();
		System.out.println(employees+"sumit");
		HttpHeaders headers = new HttpHeaders();
		Employee emp = new Employee();
	   
		headers.add("cookie","secret");
		headers.add("token","dfafdffbbsdfdufdsf");
		headers.add("timestamp",LocalDateTime.now().toString());
		return new ResponseEntity<List<Employee>>(employees, headers,HttpStatus.OK);
	}
	
	@PostMapping("/employees")
	public ResponseEntity<Employee> saveTheEmployeeDetails(@RequestBody Employee emp){
		Employee employee =(Employee)employeeRepository.save(emp);
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	@GetMapping("/employees/{id}")
	public ResponseEntity<Employee> getEmployeById(@PathVariable int id){
		Employee employee =employeeRepository.findById(id).get();
		return new ResponseEntity<Employee>(employee,HttpStatus.OK);
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<Void> deleteEmployeById(@PathVariable int id){
		employeeRepository.deleteById(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
}
