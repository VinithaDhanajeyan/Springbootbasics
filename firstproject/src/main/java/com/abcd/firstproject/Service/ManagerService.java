package com.abcd.firstproject.Service;

import com.abcd.firstproject.DTO.ManagerDTO;
import com.abcd.firstproject.Entity.Manager;
import com.abcd.firstproject.repository.ManRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ManagerService {

    @Autowired
    private ManRepository rep;

//    public List<Manager> getAll() {
//        return rep.findAll();
//    }
public List<ManagerDTO> getAll() {
      List<Manager> oldlist = rep.findAll();
      List<ManagerDTO> newlist = new ArrayList<>();
      oldlist.stream().forEach(a->{
          ManagerDTO managerdto = entityToDto(a);
          newlist.add(managerdto);
      });
      return newlist;
  }


    public Manager createManager(Manager manager) {
        return rep.save(manager);
    }

    public ManagerDTO getById(int id) {
        Manager oldmanager = rep.findById(id).get();
        ManagerDTO newmanager = entityToDto(oldmanager);
//        newmanager.setName(oldmanager.getName());
//        newmanager.setBranch(oldmanager.getBranch());
        return newmanager;
    }
    public ManagerDTO entityToDto(Manager oldmanager){
        ManagerDTO newmanager = new ManagerDTO();
        newmanager.setName(oldmanager.getName());
        newmanager.setBranch(oldmanager.getBranch());
        return newmanager;
    }


    public Manager getByName(String name) {
        return rep.getByName(name);
    }


    public String deleteManager(int id) {
        if (rep.findById(id).isEmpty()) {
            return "Manager not found";
        }
        rep.deleteById(id);
        return "Manager deleted successfully";
    }
    public List<Manager> saveMultiple(List<Manager> managers) {
        return rep.saveAll(managers);
    }
}