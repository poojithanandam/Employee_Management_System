package com.employee.Service;
import com.employee.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import com.employee.entity.employee_details;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class employeeService {
    private final EmployeeRepository employeeRepository;
    public employeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    public employee_details getEmployee(int id){
        employee_details existing=employeeRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"employee not found" +id)); 
        return existing;
    }
    public employee_details addEmployee(employee_details employee){
        return employeeRepository.save(employee);
    }
    public employee_details updateEmployee(int id, employee_details employee){
        employee_details existing=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        return employeeRepository.save(existing);
    }
    public void deleteEmployee(int id){
        employee_details existing=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
        employeeRepository.delete(existing);
    }

}
