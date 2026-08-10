package com.leaveflow.employee_service.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.leaveflow.employee_service.dto.EmployeeRequestDTO;
import com.leaveflow.employee_service.dto.EmployeeResponseDTO;
import com.leaveflow.employee_service.entity.Employee;
import com.leaveflow.employee_service.entity.StatutEmploye;
import com.leaveflow.employee_service.exception.DuplicateEmployeeException;
import com.leaveflow.employee_service.exception.EmployeeNotFoundException;
import com.leaveflow.employee_service.mapper.EmployeeMapper;
import com.leaveflow.employee_service.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
	
	private final EmployeeRepository employeeRepository;
	private final EmployeeMapper employeeMapper;
	
	private Employee resolveManager(Long managerId) {
        if (managerId == null) return null;
        return employeeRepository.findById(managerId)
                .orElseThrow(() -> new EmployeeNotFoundException(managerId));
    }
	
	@Override
	public EmployeeResponseDTO create(EmployeeRequestDTO dto) {
		if (employeeRepository.existsByEmail(dto.getEmail())) {
			throw new DuplicateEmployeeException("Un employé existe déjà avec l'email :"+dto.getEmail());		
		}
		if(employeeRepository.existsByMatricule(dto.getMatricule())) {
			throw new DuplicateEmployeeException("Un employé existe déjà avec ce matricule : " + dto.getMatricule());
		}
		Employee manager =resolveManager(dto.getManagerId());
		Employee employee =Employee.builder()
				.matricule(dto.getMatricule())
				.nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .departement(dto.getDepartement())
                .poste(dto.getPoste())
                .manager(manager)
                .dateEmbauche(dto.getDateEmbauche())
                .statut(dto.getStatut() != null ? dto.getStatut() : StatutEmploye.ACTIF)
                .tenantId(dto.getTenantId())
                .build();
		return employeeMapper.toResponseDTO(employeeRepository.save(employee));
	}

	@Override
    @Transactional(readOnly = true)
	public EmployeeResponseDTO getById(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()->new EmployeeNotFoundException(id) );
		return employeeMapper.toResponseDTO(employee);
	}

	@Override
    @Transactional(readOnly = true)//transaction destinée uniquement à lire des données, sans les modifier.
	public List<EmployeeResponseDTO> getAll(String tenantId) {
		return employeeRepository.findByTenantId(tenantId).stream()
				.map(employeeMapper::toResponseDTO)
				.toList();
				
	}

	@Override
	
	public EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto) {
		
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()->new EmployeeNotFoundException(id));
		employee.setNom(dto.getNom());
		employee.setPrenom(dto.getPrenom());
        employee.setDepartement(dto.getDepartement());
        employee.setPoste(dto.getPoste());
        employee.setManager(resolveManager(dto.getManagerId()));
        employee.setStatut(dto.getStatut());
        // email et matricule volontairement non modifiables ici (identifiants métier)

		return employeeMapper.toResponseDTO(employeeRepository.save(employee));
	}

	@Override
	public void delete(Long id) {
		if(!employeeRepository.existsById(id)) {
			throw new EmployeeNotFoundException(id);
		}
		employeeRepository.deleteById(id);
	}

	@Override
	public List<EmployeeResponseDTO> getSubordinates(Long managerId) {
		return employeeRepository.findSubordinates(managerId).stream()
				.map(employeeMapper::toResponseDTO)
				.toList();
	}

}
