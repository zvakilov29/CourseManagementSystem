package com.ltc.coursemanagementsystem.mapper;

import com.ltc.coursemanagementsystem.dto.department.DepartmentRequestDto;
import com.ltc.coursemanagementsystem.dto.department.DepartmentResponseDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeRequestDto;
import com.ltc.coursemanagementsystem.model.Department;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    Department toEntity(DepartmentRequestDto departmentRequestDto);

    DepartmentResponseDto toDto(Department department);

    void updateEntity(DepartmentRequestDto departmentRequestDto, @MappingTarget Department department);
}
