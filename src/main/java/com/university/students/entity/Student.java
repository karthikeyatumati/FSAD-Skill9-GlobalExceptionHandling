package com.university.students.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private double cgpa;

    public Student() {}

    public Student(String name, String department, int year, double cgpa) {
        this.name       = name;
        this.department = department;
        this.year       = year;
        this.cgpa       = cgpa;
    }

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }
    public String getName()                { return name; }
    public void setName(String name)       { this.name = name; }
    public String getDepartment()          { return department; }
    public void setDepartment(String d)    { this.department = d; }
    public int getYear()                   { return year; }
    public void setYear(int year)          { this.year = year; }
    public double getCgpa()                { return cgpa; }
    public void setCgpa(double cgpa)       { this.cgpa = cgpa; }
}
