package com.ltc.coursemanagementsystem.dto.employee;

import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeRequestDto {

    String fullName;

    @Positive
    Double salary;

    Long departmentId;

}
