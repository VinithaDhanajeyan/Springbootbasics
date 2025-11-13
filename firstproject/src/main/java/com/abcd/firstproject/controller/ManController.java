package com.abcd.firstproject.controller;

import com.abcd.firstproject.DTO.ManagerDTO;
import com.abcd.firstproject.Entity.Manager;
import com.abcd.firstproject.Service.ManagerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
public class ManController {

    @Autowired
    private ManagerService managerService;


//    @GetMapping("/all")
//    public List<Manager> getAllManagers() {
//        return managerService.getAll();
//    }
@GetMapping("/all")
public List<ManagerDTO> getAllManagers() {
    return managerService.getAll();
}


    @PostMapping("/create")
    public Manager createManager(@Valid @RequestBody Manager manager) {
        return managerService.createManager(manager);
    }


    @GetMapping("/{id}")
    public ManagerDTO getById(@PathVariable int id) {
        return managerService.getById(id);
    }


    @GetMapping("/name/{name}")
    public Manager getByName(@PathVariable String name) {
        return managerService.getByName(name);
    }


    @DeleteMapping("/{id}")
    public String deleteManager(@PathVariable int id) {
        return managerService.deleteManager(id);
    }


    @PostMapping("/bulk")
    public List<Manager> createMultipleManagers(@RequestBody List<Manager> managers) {
        return managerService.saveMultiple(managers);
    }
}