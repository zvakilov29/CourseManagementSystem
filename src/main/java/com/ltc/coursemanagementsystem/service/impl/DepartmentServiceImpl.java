package com.ltc.coursemanagementsystem.service.impl;

import com.ltc.coursemanagementsystem.dto.department.DepartmentRequestDto;
import com.ltc.coursemanagementsystem.dto.department.DepartmentResponseDto;
import com.ltc.coursemanagementsystem.mapper.DepartmentMapper;
import com.ltc.coursemanagementsystem.mapper.EmployeMapper;
import com.ltc.coursemanagementsystem.model.Department;
import com.ltc.coursemanagementsystem.repo.DepartmentRepository;
import com.ltc.coursemanagementsystem.service.DepartmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper  departmentMapper;
    private final EmployeMapper   employeMapper;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper, EmployeMapper employeMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
        this.employeMapper = employeMapper;
    }

    @Override
    public DepartmentResponseDto create(DepartmentRequestDto departmentRequestDto) {
        Department department = departmentMapper.toEntity(departmentRequestDto);

        return departmentMapper.toDto(departmentRepository.save(department));
    }

    @Override
    public DepartmentResponseDto getById(Long id) {
        Department department = departmentRepository.findById(id).orElse(null);
        DepartmentResponseDto departmentResponseDto = departmentMapper.toDto(department);

        departmentResponseDto.setEmployees(department.getEmployees().stream()
                .map(employeMapper::toDto)
                .toList());

        return departmentResponseDto;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public Page<DepartmentResponseDto> getAll(Pageable pageable) {
        return null;
    }

    @Override
    public DepartmentResponseDto updateById(Long id, DepartmentRequestDto departmentRequestDto) {
        return null;
    }
}
