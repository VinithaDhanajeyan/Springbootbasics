package com.abcd.firstproject.Service;

import com.abcd.firstproject.Entity.Employee;
import com.abcd.firstproject.repository.EmpRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)

class EmployeeServiceTest {
    //Mocking object //Mocking object is not possible in interfaces
    @Mock
    EmpRepository emprepo;
    @InjectMocks
    EmployeeServiceImp empservice;
    @Test
    void createEmployee() {
        // Data Preparations
        Employee emp = new Employee();
        emp.setId(1);
        emp.setName("Vini");
        emp.setEmail("vini@gmail.com");
        // Writing test cases
        Mockito.when(emprepo.save(emp)).thenReturn(emp);
        Employee savedEmployee = empservice.createEmployee(emp);
        //Assertions.assertEquals("Vini",savedEmployee.getName());
        assertNull(savedEmployee);

    }
}