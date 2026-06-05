package com.ltc.coursemanagementsystem.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@FieldDefaults(level= AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Employees")
public class Employee {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long  id;

    @Column(name = "Ishchilerin adlari")
    String fullName;

    @Column(name = "Ichcilerin maashi" )

    Double salary;


    @ManyToOne(fetch = FetchType.LAZY)
            @JoinColumn(name = "department_id")
    Department department;

}
