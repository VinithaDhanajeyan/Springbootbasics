package com.abcd.firstproject.Service;
import com.abcd.firstproject.Entity.Employee;
import com.abcd.firstproject.repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    EmpRepository repo;

    public List<Employee> multipleusers(List<Employee> employees) {
        return repo.saveAll(employees);
    }

    public List<Employee> getAll(){
        return repo.findAll();
    }
    public Employee createEmployee(Employee employee){
        return repo.save(employee);
    }
    public Employee getById(int id) {
        return repo.findById(id).get();
    }
    public Employee getByName(String name) {
        return repo.getByName(name);
    }
    public String deleteStudent(int id) {
        if(repo.findById(id).isEmpty()){
            return "Student not found";
        }
        repo.deleteById(id);
        return "Student deleted successfully";
    }



}
