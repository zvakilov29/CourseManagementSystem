package com.ltc.coursemanagementsystem.mapper;

import com.ltc.coursemanagementsystem.dto.employee.EmployeeRequestDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeResponseDto;
import com.ltc.coursemanagementsystem.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmployeMapper {


    @Mapping(source = "departmentId", target = "department.id")
    Employee toEntity(EmployeeRequestDto employeeRequestDto);

    @Mapping(source = "department.name", target = "departmentName")
    EmployeeResponseDto toDto(Employee employee);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department",ignore = true)
    void updateEntity(EmployeeRequestDto employeeRequestDto, @MappingTarget Employee employee);
}
