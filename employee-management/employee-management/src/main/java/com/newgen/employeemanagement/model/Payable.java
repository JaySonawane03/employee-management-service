package com.newgen.employeemanagement.model;

public interface Payable {

    double calculateMonthlySalary();

    default double calculateAnnualSalary() {
        return calculateMonthlySalary() * 12;
    }
}
