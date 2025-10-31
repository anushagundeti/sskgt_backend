package com.example.sskgt.core.service;

import com.example.sskgt.api.dto.EmployeeRequestDTO;
import com.example.sskgt.core.enums.EmployeeStatus;
import com.example.sskgt.core.model.Employee;
import com.example.sskgt.core.repository.EmployeeRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // -------------------------------
    // CREATE EMPLOYEE (main logic)
    // -------------------------------
    @Transactional
    public Employee createEmployee(EmployeeRequestDTO dto) {

        // 1️⃣ Duplicate validation
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (employeeRepository.existsByPhoneNumber(dto.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists");
        }

        // 2️⃣ Create new entity
        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setAddress(dto.getAddress());
        employee.setDateOfBirth(dto.getDateOfBirth());
        employee.setRole(dto.getRole());
        employee.setEmploymentType(dto.getEmploymentType());
        employee.setStatus(dto.getStatus() != null ? dto.getStatus() : EmployeeStatus.ACTIVE);
        employee.setJoinDate(dto.getJoinDate() != null ? dto.getJoinDate() : LocalDate.now());
        // 3️⃣ Handle nullable fields

        // 3️⃣ Handle generated fields
        employee.setEmployeeCode(
                dto.getEmployeeCode() != null ? dto.getEmployeeCode() : generateEmployeeCode()
        );

        // 4️⃣ Encode password (or default)
        String rawPassword = dto.getPassword() != null ? dto.getPassword() : generateDefaultPassword(dto);
        employee.setPassword(passwordEncoder.encode(rawPassword));

        // 5️⃣ Save & return
        return employeeRepository.save(employee);
    }

    public boolean validateAdminCredentials(String email, String password) {
        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
        if (!"ADMIN".equalsIgnoreCase(emp.getRole().name())) {
            throw new RuntimeException("Access denied: not an admin");
        }
        return passwordEncoder.matches(password, emp.getPassword());
    }


    // -------------------------------
    // UTILITY METHODS
    // -------------------------------
    private String generateEmployeeCode() {
        long count = employeeRepository.count() + 1;
        return String.format("SSKGT%03d", count);
    }

    private String generateDefaultPassword(EmployeeRequestDTO dto) {
        return dto.getFirstName().toLowerCase() + "@123";
    }

    // -------------------------------
    // OTHER CRUD METHODS
    // -------------------------------
    @Transactional
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Transactional
    public List<Employee> saveAll(List<Employee> employees) {
        return employeeRepository.saveAll(employees);
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> findByEmployeeCode(String employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode);
    }

    public Optional<Employee> findByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    public boolean existsByEmail(String email) {
        return employeeRepository.existsByEmail(email);
    }

    public boolean existsByPhoneNumber(String phoneNumber) {
        return employeeRepository.existsByPhoneNumber(phoneNumber);
    }
}
