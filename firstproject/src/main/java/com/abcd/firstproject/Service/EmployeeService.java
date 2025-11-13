package com.abcd.firstproject.Service;

import com.abcd.firstproject.DTO.EmployeeDTO;
import com.abcd.firstproject.Entity.Employee;
import com.abcd.firstproject.exceptions.ResourseNotFoundException;

import java.util.List;

public interface EmployeeService {
    List<Employee> multipleusers(List<Employee> employees);
//
List<EmployeeDTO> getAll();
    Employee createEmployee(Employee employee);
    //Employee getById(int id) ;
    EmployeeDTO getById(int id);
    Employee updateEmployee(int id, Employee employee) ;
    Employee getByName(String name);
    String deleteEmployee(int id) ;

}
