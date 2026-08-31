package com.emmyscode.library.service;

import com.emmyscode.library.dto.LoginRequest;
import com.emmyscode.library.dto.LoginResponse;
import com.emmyscode.library.dto.SignUpRequest;
import com.emmyscode.library.entity.Admin;
import com.emmyscode.library.entity.Student;
import com.emmyscode.library.repository.AdminRepository;
import com.emmyscode.library.repository.StudentRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.emmyscode.library.security.JwtService;
import com.emmyscode.library.config.CustomUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public AuthService(StudentRepository studentRepository,
                       AdminRepository adminRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       CustomUserDetailsService userDetailsService) {
        this.studentRepository = studentRepository;
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    public String signUp(SignUpRequest request) {
        if (studentRepository.existsByUsername(request.getUsername()) || adminRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username '" + request.getUsername() + "' is already taken");
        }

        String type = request.getAccountType() != null ? request.getAccountType().toUpperCase() : "";

        if ("ADMIN".equals(type)) {
            Admin admin = new Admin(
                    request.getUsername(),
                    passwordEncoder.encode(request.getPassword())
            );
            adminRepository.save(admin);
            return "Admin registered successfully";
        } else {
            // Default to student
            Student student = new Student(
                    request.getUsername(),
                    passwordEncoder.encode(request.getPassword())
            );
            studentRepository.save(student);
            return "Student registered successfully";
        }
    }

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String jwtToken = jwtService.generateToken(userDetails);
        
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(r -> r.replace("ROLE_", ""))
                .findFirst()
                .orElse("STUDENT");

        return new LoginResponse("Login successful", request.getUsername(), role, jwtToken);
    }
}
