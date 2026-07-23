package com.leaveflow.employee_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.leaveflow.employee_service.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
	Optional<Employee> findByEmail(String email);
	Optional<Employee> findByMatricule(String matricule);
	boolean existsByEmail(String email);
	boolean existsByMatricule(String matricule);
	List<Employee>findByTenantId(String tenantId);
	
	@Query("SELECT e FROM Employee e where e.manager.id=:managerId")
	List<Employee>findSubordinates(@Param("managerId") Long managerId);
	
}
