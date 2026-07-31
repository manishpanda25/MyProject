package com.manish.service;

import com.manish.dto.EmployeeRequest;
import com.manish.dto.EmployeeResponse;
import com.manish.entity.Employee;

import java.util.List;

public interface EmployeeService {

	EmployeeResponse saveEmployee(
	        EmployeeRequest request);

    Employee getEmployee(Long id);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}