package com.leaveflow.employee_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.leaveflow.employee_service.dto.EmployeeRequestDTO;
import com.leaveflow.employee_service.dto.EmployeeResponseDTO;
import com.leaveflow.employee_service.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	@PostMapping
	public ResponseEntity<EmployeeResponseDTO> create(@Valid @RequestBody EmployeeRequestDTO dto){
		EmployeeResponseDTO created =employeeService.create(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id){
		return ResponseEntity.ok(employeeService.getById(id));
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeResponseDTO>> getAll(@RequestParam String tenantId){
		return ResponseEntity.ok(employeeService.getAll(tenantId));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id,
			@Valid @RequestBody EmployeeRequestDTO dto){
		EmployeeResponseDTO updated =employeeService.update(id, dto);
		return ResponseEntity.ok(updated);
	}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{managerId}/subordinates")
    public ResponseEntity<List<EmployeeResponseDTO>> getSubordinates(@PathVariable Long managerId) {
        return ResponseEntity.ok(employeeService.getSubordinates(managerId));
    }
}
