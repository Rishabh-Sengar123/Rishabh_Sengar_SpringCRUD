package com.studentmgmt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ┌─────────────────────────────────────────────────────────────┐
 * │  StudentManagementApplication  –  Application Entry Point   │
 * └─────────────────────────────────────────────────────────────┘
 *
 * @SpringBootApplication is a shortcut for three annotations:
 *   • @Configuration       – marks this class as a source of bean definitions
 *   • @EnableAutoConfiguration – tells Spring Boot to auto-configure beans
 *   • @ComponentScan       – scans all sub-packages for Spring components
 *
 * Run with:  mvn spring-boot:run   OR   java -jar target/student-management-1.0.0.jar
 */
@SpringBootApplication
public class StudentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("\n✅  Student Management API is running!");
        System.out.println("   → API Base    : http://localhost:8080/students");
        System.out.println("   → H2 Console  : http://localhost:8080/h2-console\n");
    }
}
