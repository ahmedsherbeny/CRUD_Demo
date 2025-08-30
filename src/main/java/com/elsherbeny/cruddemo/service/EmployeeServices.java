package com.elsherbeny.cruddemo.service;

import com.elsherbeny.cruddemo.entity.Employee;

import java.util.List;

public interface EmployeeServices {
    List<Employee> findAll();

    Employee findById(Integer id);

    Employee save(Employee employee);

    void deleteEmployee(int id);
}
