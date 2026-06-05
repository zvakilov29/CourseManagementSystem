package com.ltc.coursemanagementsystem.service.impl;

import com.ltc.coursemanagementsystem.dto.employee.EmployeeRequestDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeResponseDto;
import com.ltc.coursemanagementsystem.mapper.EmployeMapper;
import com.ltc.coursemanagementsystem.model.Department;
import com.ltc.coursemanagementsystem.model.Employee;
import com.ltc.coursemanagementsystem.repo.DepartmentRepository;
import com.ltc.coursemanagementsystem.repo.EmployeeRepository;
import com.ltc.coursemanagementsystem.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeMapper  employeMapper;
    private final DepartmentRepository departmentRepository;


    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeMapper employeMapper, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.employeMapper = employeMapper;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public EmployeeResponseDto create(EmployeeRequestDto employeeRequestDto) {
        Department department = departmentRepository.findById(employeeRequestDto.getDepartmentId()).orElseThrow(
                ()-> new RuntimeException("Not found department")
        );

        Employee employee = employeMapper.toEntity(employeeRequestDto);
        employee.setDepartment(department);

//        Employee save = employeeRepository.save(employee);
//
//        return employeMapper.toDto(save);

        return employeMapper.toDto(employeeRepository.save(employee));


    }

    @Override
    public EmployeeResponseDto getById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Not found employee")
        );

        return employeMapper.toDto(employee);

    }

    @Override
    public Page<EmployeeResponseDto> getAll(Pageable pageable) {
        return employeeRepository.findAll(pageable).map(employeMapper::toDto);
    }

    @Override
    public EmployeeResponseDto updateById(Long id, EmployeeRequestDto employeeRequestDto) {
        Department department = departmentRepository.findById(employeeRequestDto.getDepartmentId()).orElseThrow(
                ()-> new RuntimeException("Not found department")
        );

        Employee employee=  employeeRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Not found employee")
        );

        employeMapper.updateEntity(employeeRequestDto,employee);
        employee.setDepartment(department);

        return employeMapper.toDto(employeeRepository.save(employee));
    }

    @Override
    public void deleteById(Long id) {
        employeeRepository.deleteById(id);


    }
}
