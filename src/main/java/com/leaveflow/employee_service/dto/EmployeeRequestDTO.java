package com.leaveflow.employee_service.dto;


import java.time.LocalDate;

import com.leaveflow.employee_service.entity.StatutEmploye;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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
public class EmployeeRequestDTO {
		@NotBlank(message="Le matricule est obligatoire")
		private String matricule;
		@NotBlank(message = "Le prénom est obligatoire")
		private String prenom;
		@NotBlank(message = "Le nom est obligatoire")
		private String nom;
		@NotBlank(message = "L'email est obligatoire")
		@Email(message = "Format d'email invalide")
		private String email;
		private String departement;
		private String poste;
		private Long managerId;
		@NotNull(message = "La date d'embauche est obligatoire")
		@PastOrPresent(message = "La date d'embauche ne peut pas être dans le futur")
	    private LocalDate dateEmbauche;
		private StatutEmploye statut;
	    @NotBlank(message = "Le tenantId est obligatoire")
	    private String tenantId;
}
