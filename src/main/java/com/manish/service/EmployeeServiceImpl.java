package com.manish.service;

import com.manish.dto.EmployeeRequest;
import com.manish.dto.EmployeeResponse;
import com.manish.entity.Employee;
import com.manish.exception.ResourceNotFoundException;
import com.manish.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	@Override
	@Transactional(readOnly = true)
	public Employee getEmployee(Long id) {

		return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
		        "Employee Not Found"));
	}

	@Override
	@Transactional(readOnly = true)
	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {

		Employee dbEmployee = getEmployee(id);

		dbEmployee.setName(employee.getName());
		dbEmployee.setEmail(employee.getEmail());
		dbEmployee.setDepartment(employee.getDepartment());
		dbEmployee.setSalary(employee.getSalary());

		return repository.save(dbEmployee);
	}

	@Override
	public void deleteEmployee(Long id) {

		Employee employee = getEmployee(id);

		repository.delete(employee);
	}

	@Override
	public EmployeeResponse saveEmployee(EmployeeRequest request) {
		Employee employee = Employee.builder()

				.name(request.getName())

				.email(request.getEmail())

				.department(request.getDepartment())

				.salary(request.getSalary())

				.build();

		Employee saved = repository.save(employee);

		return EmployeeResponse.builder()

				.id(saved.getId())

				.name(saved.getName())

				.email(saved.getEmail())

				.department(saved.getDepartment())

				.salary(saved.getSalary())

				.build();
	}
}