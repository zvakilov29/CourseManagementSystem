package com.ltc.coursemanagementsystem.controller;

import com.ltc.coursemanagementsystem.dto.department.DepartmentRequestDto;
import com.ltc.coursemanagementsystem.dto.department.DepartmentResponseDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeRequestDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeResponseDto;
import com.ltc.coursemanagementsystem.service.impl.DepartmentServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentServiceImpl departmentService;

    public DepartmentController(DepartmentServiceImpl departmentService) {
        this.departmentService = departmentService;
    }


    @PostMapping("/create")
    public ResponseEntity<DepartmentResponseDto> post(@RequestBody DepartmentRequestDto departmentRequestDto) {
        DepartmentResponseDto departmentResponseDto = departmentService.create(departmentRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(departmentResponseDto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> getById(@PathVariable Long id) {
        DepartmentResponseDto departmentResponseDto = departmentService.getById(id);
        return ResponseEntity.ok().body(departmentResponseDto);

    }
}
