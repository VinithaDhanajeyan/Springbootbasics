package com.abcd.firstproject.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Manager")
public class Manager {
    @Id
    private int id;
    private String name;
    private String branch;
    private String email;
    @OneToMany
//            (mappedBy="manager",cascade = CascadeType.ALL)
//        @JsonIgnore
    private List<Employee> employees;


}

