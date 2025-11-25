package com.jsp.serviceIMPL;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.model.Employee;
import com.jsp.repository.EmployeeRepo;
import com.jsp.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
	private EmployeeRepo employeeRepo; 
	
	@Override
	public Employee addEmployee(Employee employee) {
		Employee emp=employeeRepo.save(employee);
		return emp;
	}

	@Override
	public String removeEmployee(int id) {
		employeeRepo.deleteById(id);
		return "Deleted the data successfully...!";
	}

	@Override
	public Optional<Employee> fingEmpById(Integer id) {
		Optional<Employee> emp=employeeRepo.findById(id);
		if(emp.isPresent()) {
			return emp;
		}
		else {
		return null;
		}
	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> empList = employeeRepo.findAll();
		return empList;
	}

	@Override
	public String updateEmployee(Integer id) {
		Optional<Employee> emp=employeeRepo.findById(id);
		if(emp.isPresent()) {
			Employee existingEmployee =emp.get();
			employeeRepo.save(existingEmployee);
			return "updated successfully....";
		}
		else {
			return "Employee not found";
		}
		
	}

}
