package com.leaveflow.employee_service.service;

import java.util.List;

import com.leaveflow.employee_service.dto.EmployeeRequestDTO;
import com.leaveflow.employee_service.dto.EmployeeResponseDTO;

public interface EmployeeService {
	EmployeeResponseDTO create(EmployeeRequestDTO dto);
	EmployeeResponseDTO getById(Long id);
	List<EmployeeResponseDTO> getAll(String tenantId);
	EmployeeResponseDTO update(Long id,EmployeeRequestDTO dto);
	void delete(Long id);
	List<EmployeeResponseDTO> getSubordinates(Long managerId);

}
