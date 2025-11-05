package com.abcd.firstproject.Service;

import com.abcd.firstproject.Entity.Manager;
import com.abcd.firstproject.repository.ManRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ManagerService {

    @Autowired
    private ManRepository rep;

    // Save multiple managers
    public List<Manager> saveMultiple(List<Manager> managers) {
        return rep.saveAll(managers);
    }

    // Get all managers
    public List<Manager> getAll() {
        return rep.findAll();
    }

    // Create a single manager
    public Manager createManager(Manager manager) {
        return rep.save(manager);
    }

    // Get by ID
    public Manager getById(int id) {
        Optional<Manager> m = rep.findById(id);
        return m.orElse(null);
    }


    public Manager getByName(String name) {
        return rep.getByName(name);
    }

    // Delete manager
    public String deleteManager(int id) {
        if (rep.findById(id).isEmpty()) {
            return "Manager not found";
        }
        rep.deleteById(id);
        return "Manager deleted successfully";
    }
}
