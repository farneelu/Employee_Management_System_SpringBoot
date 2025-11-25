package com.jsp.service;

import java.util.List;
import java.util.Optional;

import com.jsp.model.Employee;

public interface EmployeeService {
	
	 public Employee addEmployee(Employee employee); 
	 
	 public String removeEmployee(int id);
	 
	 public Optional<Employee> fingEmpById(Integer id);
	 
	 public List<Employee> getAllEmployee();
	 
	 public String updateEmployee(Integer id);
	 
	 
	 
		 


}
