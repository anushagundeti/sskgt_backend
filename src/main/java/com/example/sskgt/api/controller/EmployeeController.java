package com.example.sskgt.api.controller;

import com.example.sskgt.api.dto.EmployeeRequestDTO;
import com.example.sskgt.core.model.Employee;
import com.example.sskgt.core.repository.EmployeeRepository;
import com.example.sskgt.core.service.EmployeeExcelService;
import com.example.sskgt.core.service.EmployeeService;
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
    private final EmployeeService employeeService; // <-- add this

    public EmployeeController(EmployeeRepository employeeRepository,
                              EmployeeExcelService excelService,
                              EmployeeService employeeService) {  // <-- updated constructor
        this.employeeRepository = employeeRepository;
        this.excelService = excelService;
        this.employeeService = employeeService;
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

    // --- new manual create endpoint ---
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeRequestDTO request) {
        Employee saved = employeeService.createEmployee(request);
        return ResponseEntity.ok(saved);
    }
}
