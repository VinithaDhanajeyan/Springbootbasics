package com.abcd.firstproject.repository;

import com.abcd.firstproject.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpRepository extends JpaRepository<Employee,Integer> {


    Employee getByName(String name);
}
