package com.leaveflow.employee_service.dto;

import java.time.LocalDate;

import com.leaveflow.employee_service.entity.StatutEmploye;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDTO {
	private Long id;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private String departement;
    private String poste;

    private Long managerId;
    private String managerNomComplet;

    private LocalDate dateEmbauche;
    private StatutEmploye statut;
    private String tenantId;
}
