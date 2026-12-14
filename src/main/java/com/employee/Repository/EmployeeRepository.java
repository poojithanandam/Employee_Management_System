package com.employee.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.employee.entity.employee_details;

public interface EmployeeRepository extends JpaRepository<employee_details, Integer>{
    
}
