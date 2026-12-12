package com.newgen.employeemanagement.service;

import com.newgen.employeemanagement.dao.EmployeeDAO;
import com.newgen.employeemanagement.model.Employee;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService{

    private static final Logger log = LogManager.getLogger(EmployeeService.class);
    @Autowired
    private EmployeeDAO employeeDAO;

    public Employee save(Employee employee) {
        return employeeDAO.save(employee);
    }

    public List<Employee> findAll(){
        return employeeDAO.findAll();
    }

    public void update(Employee employee) {
        var updatedEmployee = employeeDAO.save(employee);
        log.info("Updated employee with id:{}",updatedEmployee.getId());
    }

    public void delete(Integer id) {
        employeeDAO.deleteById(id);
        log.info("Deleted employee with id:{}",id);
    }

}
