package com.ltc.coursemanagementsystem.controller;

import com.ltc.coursemanagementsystem.dto.employee.EmployeeRequestDto;
import com.ltc.coursemanagementsystem.dto.employee.EmployeeResponseDto;
import com.ltc.coursemanagementsystem.service.impl.EmployeeServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeServiceImpl employeeService;

    public EmployeeController(EmployeeServiceImpl employeeService) {
        this.employeeService = employeeService;
    }


    @PostMapping("/create")
    public ResponseEntity<EmployeeResponseDto> post(@RequestBody EmployeeRequestDto employeeRequestDto) {
        EmployeeResponseDto employeeResponseDto = employeeService.create(employeeRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(employeeResponseDto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getById(@PathVariable Long id) {
        EmployeeResponseDto employeeResponseDto = employeeService.getById(id);
        return ResponseEntity.ok().body(employeeResponseDto);

    }
}
