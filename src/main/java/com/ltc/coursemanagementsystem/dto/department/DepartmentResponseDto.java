package com.ltc.coursemanagementsystem.dto.department;

import com.ltc.coursemanagementsystem.dto.employee.EmployeeResponseDto;
import com.ltc.coursemanagementsystem.model.Employee;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class DepartmentResponseDto {

    Long id;
    String name ;

    List<EmployeeResponseDto> employees;


}
