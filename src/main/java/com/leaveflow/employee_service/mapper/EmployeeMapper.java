package com.leaveflow.employee_service.mapper;

import org.springframework.stereotype.Component;

import com.leaveflow.employee_service.dto.EmployeeResponseDTO;
import com.leaveflow.employee_service.entity.Employee;

@Component
public class EmployeeMapper {
	public EmployeeResponseDTO toResponseDTO(Employee employee) {
		return EmployeeResponseDTO.builder()
				.id(employee.getId())
				.matricule(employee.getMatricule())
				.nom(employee.getNom())
                .prenom(employee.getPrenom())
                .email(employee.getEmail())
                .departement(employee.getDepartement())
                .poste(employee.getPoste())
                .managerId(employee.getManager() != null ? employee.getManager().getId() : null)
                .managerNomComplet(employee.getManager() != null
                        ? employee.getManager().getPrenom() + " " + employee.getManager().getNom()
                        : null)
                .dateEmbauche(employee.getDateEmbauche())
                .statut(employee.getStatut())
                .tenantId(employee.getTenantId())
                .build();
	}
}
