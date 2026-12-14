package com.employee.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.employee.entity.employee_details;
import com.employee.Service.employeeService;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final employeeService employeeService;
    public EmployeeController(employeeService employeeService){
        this.employeeService=employeeService;
    }
    @GetMapping
    public String getEmployee(){
        return "Hello employee";
    }
    @GetMapping("/{id}")
    public employee_details getEmployee(@PathVariable int id){
        return employeeService.getEmployee(id);
    }
    @PostMapping
    public employee_details addEmployee(@RequestBody employee_details employee){
        return employeeService.addEmployee(employee);
    }
    @PutMapping("/{id}")
    public employee_details updateEmployee(@PathVariable int id, @RequestBody employee_details employee){
        return employeeService.updateEmployee(id,employee);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}
