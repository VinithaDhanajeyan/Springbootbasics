package com.abcd.firstproject.repository;

import com.abcd.firstproject.Entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManRepository extends JpaRepository<Manager, Integer> {
    Manager getByName(String name);
}

