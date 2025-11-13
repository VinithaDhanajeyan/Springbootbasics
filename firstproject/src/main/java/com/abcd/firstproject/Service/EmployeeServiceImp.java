package com.abcd.firstproject.Service;
import com.abcd.firstproject.DTO.EmployeeDTO;
import com.abcd.firstproject.DTO.ManagerDTO;
import com.abcd.firstproject.Entity.Employee;
import com.abcd.firstproject.Entity.Manager;
import com.abcd.firstproject.exceptions.ResourseNotFoundException;
import com.abcd.firstproject.repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImp implements EmployeeService{
    @Autowired
    EmpRepository repo;

    public List<Employee> multipleusers(List<Employee> employees) {
        return repo.saveAll(employees);
    }

//    public List<Employee> getAll(){
//        return repo.findAll();
//    }
    public Employee createEmployee(Employee employee){
        return repo.save(employee);
    }
//    public Employee getById(int id) {
//        return repo.findById(id).orElseThrow(()->new ResourseNotFoundException("Student id not found"));
//    }
   public EmployeeDTO getById(int id){
        Employee oldemp = repo.findById(id).get();
        EmployeeDTO newemp=entToDto(oldemp);
//        newemp.setName(oldemp.getName());
//        newemp.setEmail(oldemp.getEmail());
        return newemp;
   }
   public EmployeeDTO entToDto(Employee oldemp){
        EmployeeDTO newemp = new EmployeeDTO();
       newemp.setName(oldemp.getName());
       newemp.setEmail(oldemp.getEmail());
       return newemp;

   }
    public List<EmployeeDTO> getAll() {
        List<Employee> oldlist = repo.findAll();
        List<EmployeeDTO> newlist = new ArrayList<>();
        oldlist.stream().forEach(a->{
            EmployeeDTO employeedto = entToDto(a);
            newlist.add(employeedto);
        });
        return newlist;
    }

    public Employee updateEmployee(int id, Employee employee) {
        Employee existingEmployee=repo.findById(id).get();
        if (existingEmployee==null){
            return null;
        }
        existingEmployee.setBranch(employee.getBranch());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setName(employee.getName());
        repo.save(existingEmployee);
        return existingEmployee;
    }
    public Employee getByName(String name) {
        return repo.getByName(name);
    }
    public String deleteEmployee(int id) {
        if(repo.findById(id).isEmpty()){
            return "Employee not found";
        }
        repo.deleteById(id);
        return "Employee deleted successfully";
    }



}
