package com.newgen.employeemanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Intern extends Employee {

    protected Intern() {
    }

    @Column(name = "mentor_name")
    private String metorName;

    public Intern(String name, Department department, Double baseSalary, LocalDate hireDate,
                  String metorName) {
        super(name, department, baseSalary, hireDate);
        this.metorName = metorName;
    }

    public String getMetorName() { return metorName; }

    @Override
    public String designation() {
        return "Intern";
    }

    @Override
    protected String extraFields() {
        return "mentorName='" + metorName + "'";
    }

}
