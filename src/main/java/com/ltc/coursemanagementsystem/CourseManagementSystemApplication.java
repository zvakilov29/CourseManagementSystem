package com.ltc.coursemanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CourseManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseManagementSystemApplication.class, args);
    }




    /*
    entity -> dto -> repository -> service -> controller

    request 4 data  -> repository save -> response
    name :                                 id : 1
    surname :                               fullname : Filankesov Filankes
    password :
    email :

     */
}
