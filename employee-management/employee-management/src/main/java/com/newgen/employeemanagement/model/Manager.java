package com.newgen.employeemanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.LocalDate;

@Entity
public class Manager extends Employee implements Promotable {

    protected Manager() {
    }

    @Column(name = "team_zsize")
    private Integer teamSize;

    public Manager(String name, Department department, Double baseSalary, LocalDate hireDate,
                   Integer teamSize) {
        super(name, department, baseSalary, hireDate);
        this.teamSize = teamSize;
    }

    public Integer getTeamSize() { return teamSize; }


    @Override
    public double calculateMonthlySalary() {
        double teamBonus = teamSize * 50.0;
        return baseSalary + teamBonus;
    }

    @Override
    public String designation() {
        return "Manager";
    }


    @Override
    public String nextRole() {
        return "Senior Manager";
    }

    @Override
    protected String extraFields() {
        return "teamSize=" + teamSize;
    }

}
