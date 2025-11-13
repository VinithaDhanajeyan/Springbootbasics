package com.abcd.firstproject.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="employee")

public class Employee {
    @Id
    private int id;
    @NotBlank(message="Enter the name")
    private String name;
    private String branch;
    @Email(message = "Enter proper")
    @NotBlank(message="Enter the email")
    private String email;
    @ManyToOne
    private Manager manager;


}
