package com.eduTrack.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eduTrack.model.EmployeeBO;

public interface EmployeeRepository extends JpaRepository<EmployeeBO, Long>{

	Optional<EmployeeBO> findByName(String name);
	
	Optional<EmployeeBO> findByPayrollId(String payrollId);
	
	
	
	

}
