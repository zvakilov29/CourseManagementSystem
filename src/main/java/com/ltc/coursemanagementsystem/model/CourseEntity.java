package com.ltc.coursemanagementsystem.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level =  AccessLevel.PRIVATE)
@Table(name = "courses")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id; // 1 -> 2 -> 3 x -> 4

    @Column(name = "adlarimiz")
    String name ;
    String description ;

    String address ;


    String phone ;

    // eger yazmasam z@mail  goturmeyecek amma bele yazsam z@mail.ru goturecek
    String email ;


}
