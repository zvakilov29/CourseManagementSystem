package com.ltc.coursemanagementsystem.service;

import com.ltc.coursemanagementsystem.dto.department.DepartmentRequestDto;
import com.ltc.coursemanagementsystem.dto.department.DepartmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {

    DepartmentResponseDto create (DepartmentRequestDto departmentRequestDto);

    DepartmentResponseDto getById(Long id);

    void deleteById(Long id);

    Page<DepartmentResponseDto> getAll(Pageable pageable);

    DepartmentResponseDto updateById(Long id, DepartmentRequestDto departmentRequestDto);
}
