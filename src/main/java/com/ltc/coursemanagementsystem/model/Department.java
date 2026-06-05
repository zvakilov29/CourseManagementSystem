package com.ltc.coursemanagementsystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Null;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Data
@NoArgsConstructor @AllArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE)
@Table(name = "Departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id ;

    String name;

    @OneToMany(mappedBy = "department", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    List<Employee> employees;
}
