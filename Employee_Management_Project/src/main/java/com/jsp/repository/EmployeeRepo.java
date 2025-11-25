package com.jsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}
