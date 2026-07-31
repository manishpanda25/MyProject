package com.manish.controller;

import com.manish.dto.EmployeeRequest;
import com.manish.dto.EmployeeResponse;
import com.manish.entity.Employee;
import com.manish.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
name="Employee API",
description="Employee CRUD Operations"
)
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;
    @Operation(
    		summary="Create Employee",
    		description="Create new employee"
    		)
    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(

            @Valid
            @RequestBody
            EmployeeRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.saveEmployee(request));
    }
    @Operation(summary="Get Employee By Id")
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(
            @PathVariable Long id){

        return ResponseEntity.ok(
                service.getEmployee(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){

        return ResponseEntity.ok(
                service.getAllEmployees()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee){

        return ResponseEntity.ok(
                service.updateEmployee(id, employee)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id){

        service.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

}