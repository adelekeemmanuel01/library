package com.emmyscode.library.config;

import com.emmyscode.library.entity.Admin;
import com.emmyscode.library.entity.Book;
import com.emmyscode.library.entity.Student;
import com.emmyscode.library.repository.AdminRepository;
import com.emmyscode.library.repository.BookRepository;
import com.emmyscode.library.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final AdminRepository adminRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(StudentRepository studentRepository,
                      AdminRepository adminRepository,
                      BookRepository bookRepository,
                      PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.adminRepository = adminRepository;
        this.bookRepository = bookRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Seed default admin
        if (!adminRepository.existsByUsername("admin")) {
            Admin admin = new Admin("admin", passwordEncoder.encode("admin123"));
            adminRepository.save(admin);
            System.out.println("> Default admin created: username=admin, password=admin123");
        }

        // Seed default student
        if (!studentRepository.existsByUsername("student")) {
            Student student = new Student("student", passwordEncoder.encode("student123"));
            studentRepository.save(student);
            System.out.println("> Default student created: username=student, password=student123");
        }

        // Seed sample books
        if (bookRepository.count() == 0) {
            bookRepository.save(new Book("Clean Code", "Robert C. Martin", 5));
            bookRepository.save(new Book("Effective Java", "Joshua Bloch", 3));
            bookRepository.save(new Book("Head First Design Patterns", "Eric Freeman", 4));
            bookRepository.save(new Book("The Pragmatic Programmer", "David Thomas", 2));
            bookRepository.save(new Book("Introduction to Algorithms", "Thomas H. Cormen", 6));
            System.out.println(">>> 5 sample books seeded");
        }
    }
}
