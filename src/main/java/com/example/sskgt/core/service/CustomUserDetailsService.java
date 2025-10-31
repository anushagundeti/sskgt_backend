package com.example.sskgt.core.service;

import com.example.sskgt.core.model.Employee;
import com.example.sskgt.core.repository.EmployeeRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    public CustomUserDetailsService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        // ✅ Optional: normalize case if roles are enums
        String roleName = emp.getRole().name().toUpperCase();

        // ✅ Restrict login to admins only (as you wanted)
        if (!"ADMIN".equals(roleName)) {
            throw new UsernameNotFoundException("Access denied: only admins can log in");
        }

        // ✅ Build Spring Security user
        return User.builder()
                .username(emp.getEmail())
                .password(emp.getPassword())
                .roles(roleName) // must match Enum values like ADMIN, USER
                .build();
    }
}
