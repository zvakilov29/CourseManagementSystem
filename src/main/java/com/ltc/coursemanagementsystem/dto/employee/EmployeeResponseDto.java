package com.ltc.coursemanagementsystem.dto.employee;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonPropertyOrder({"id","fullName","salary","departmentName"})
public class EmployeeResponseDto {

    Long id;

    String fullName;

    Double salary;

    String departmentName;



}
