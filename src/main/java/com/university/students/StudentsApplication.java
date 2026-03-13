package com.university.students;

import com.university.students.entity.Student;
import com.university.students.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentsApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentsApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  University Student API - SKILL-9");
        System.out.println("  Global Exception Handling Demo");
        System.out.println("  URL: http://localhost:8080");
        System.out.println("========================================");
        System.out.println("  GET  /student           - All students");
        System.out.println("  GET  /student/{id}      - By ID");
        System.out.println("  GET  /student/abc       - Triggers TypeMismatch");
        System.out.println("  GET  /student/999       - Triggers StudentNotFound");
        System.out.println("  POST /student           - Add student");
        System.out.println("  DELETE /student/{id}    - Delete student");
        System.out.println("========================================\n");
    }

    @Bean
    CommandLineRunner loadData(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Student("Ravi Kumar",    "CSE",   3, 8.7));
                repo.save(new Student("Priya Sharma",  "IT",    2, 9.1));
                repo.save(new Student("Anil Reddy",    "AI&DS", 4, 8.3));
                repo.save(new Student("Sneha Patel",   "CSE",   1, 7.9));
                repo.save(new Student("Vikram Singh",  "ECE",   3, 8.5));
                System.out.println("[INFO] 5 sample students loaded into H2 database.");
            }
        };
    }
}
