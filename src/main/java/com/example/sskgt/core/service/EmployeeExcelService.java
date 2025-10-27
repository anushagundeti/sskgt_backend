package com.example.sskgt.core.service;

import com.example.sskgt.core.enums.*;
import com.example.sskgt.core.model.Employee;
import com.example.sskgt.core.repository.EmployeeRepository;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class EmployeeExcelService {

    private final EmployeeRepository employeeRepository;

    public EmployeeExcelService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> uploadAndSave(MultipartFile file) {
        try (InputStream is = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();
            List<Employee> employees = new ArrayList<>();

            boolean isHeader = true;
            while (rows.hasNext()) {
                Row row = rows.next();
                if (isHeader) { isHeader = false; continue; }

                // Skip completely blank rows
                if (row == null || row.getCell(0) == null || getString(row, 0).isEmpty()) {
                    continue;
                }

                Employee e = new Employee();
                e.setEmployeeCode(getString(row, 0));
                e.setFirstName(getString(row, 1));
                e.setLastName(getString(row, 2));
                e.setEmail(getString(row, 3));
                e.setPhoneNumber(getString(row, 4));
                e.setAddress(getString(row, 5));

                // --- Safe Role mapping ---
                String roleStr = getString(row, 6);
                try {
                    if (!roleStr.isEmpty()) {
                        e.setRole(Role.valueOf(roleStr.toUpperCase()));
                    } else {
                        e.setRole(Role.HELPER);
                    }
                } catch (IllegalArgumentException ex) {
                    e.setRole(Role.HELPER);
                }

                // --- Safe EmploymentType mapping ---
                String empTypeStr = getString(row, 7);
                try {
                    if (!empTypeStr.isEmpty()) {
                        e.setEmploymentType(EmploymentType.valueOf(empTypeStr.toUpperCase()));
                    } else {
                        e.setEmploymentType(EmploymentType.FULL_TIME);
                    }
                } catch (IllegalArgumentException ex) {
                    e.setEmploymentType(EmploymentType.FULL_TIME);
                }

                // --- Safe Join Date parsing ---
                String joinDateStr = getString(row, 8);
                try {
                    if (!joinDateStr.isEmpty()) {
                        e.setJoinDate(LocalDate.parse(joinDateStr));
                    } else {
                        e.setJoinDate(LocalDate.now());
                    }
                } catch (Exception ex) {
                    e.setJoinDate(LocalDate.now());
                }

                e.setStatus(EmployeeStatus.ACTIVE);
                employees.add(e);
            }

            return employeeRepository.saveAll(employees);

        } catch (Exception ex) {
            throw new RuntimeException("Failed to parse Excel file: " + ex.getMessage(), ex);
        }
    }

    private String getString(Row row, int index) {
        Cell cell = row.getCell(index);
        return cell == null ? "" : cell.toString().trim();
    }
}
