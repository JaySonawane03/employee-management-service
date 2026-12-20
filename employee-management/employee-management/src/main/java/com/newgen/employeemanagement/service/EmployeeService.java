package com.newgen.employeemanagement.service;

import com.newgen.employeemanagement.model.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(Integer id);

    Employee save(Employee employee);

    void deleteById(Integer id);

    void deleteAll();

}
