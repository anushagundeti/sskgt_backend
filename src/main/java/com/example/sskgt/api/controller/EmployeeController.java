package com.example.sskgt.api.controller;

import com.example.sskgt.core.model.Employee;
import com.example.sskgt.core.repository.EmployeeRepository;
import com.example.sskgt.core.service.EmployeeExcelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final EmployeeExcelService excelService;

    public EmployeeController(EmployeeRepository employeeRepository,
                              EmployeeExcelService excelService) {
        this.employeeRepository = employeeRepository;
        this.excelService = excelService;
    }

    @PostMapping("/upload")
    public ResponseEntity<List<Employee>> uploadExcel(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        List<Employee> saved = excelService.uploadAndSave(file);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> listEmployees() {
        return ResponseEntity.ok(employeeRepository.findAll());
    }
}
