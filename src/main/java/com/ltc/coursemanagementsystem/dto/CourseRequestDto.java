package com.ltc.coursemanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CourseRequestDto {


    @NotEmpty(message = "Bosh yaza bilmersiniz")
    @Size(min = 3,max = 100,message = "Mutleq 3 simvol ve chox olmalidir")
    String name ;
    String description ;
    String address ;
    String phone ;
    String email ;

}
