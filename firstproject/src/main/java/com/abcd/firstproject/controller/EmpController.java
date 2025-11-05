package com.abcd.firstproject.controller;

import com.abcd.firstproject.Entity.Employee;
import com.abcd.firstproject.Service.EmployeeService;
import com.abcd.firstproject.repository.EmpRepository;
import org.apache.catalina.valves.StuckThreadDetectionValve;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
        public class EmpController {
    @Autowired
    EmployeeService emp;


    @GetMapping("/getallemployee")
    public List<Employee> getEmployee() {
        return emp.getAll();
    }

    @PostMapping("/createemployee")
    public Employee createEmployee(@RequestBody Employee employee) {
        return emp.createEmployee(employee);
    }

    @GetMapping("/getbyid/{id}")
    public Employee getById(@PathVariable int id) {
        return emp.getById(id);
    }
    @GetMapping("/getbyname/{name}")
    public Employee getByName(@PathVariable String name) {
        return emp.getByName(name);
    }

    @DeleteMapping("/deletestudent/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return emp.deleteStudent(id);
    }
    @PostMapping("/multipleusers")
    public List<Employee> multipleusers(@RequestBody List<Employee> employees){
        return emp.multipleusers(employees);
    }
}


