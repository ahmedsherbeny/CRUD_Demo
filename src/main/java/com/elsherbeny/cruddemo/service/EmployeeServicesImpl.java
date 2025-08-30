package com.elsherbeny.cruddemo.service;

import com.elsherbeny.cruddemo.repo.EmployeeRepository;
import com.elsherbeny.cruddemo.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServicesImpl implements EmployeeServices {
    @Autowired
    EmployeeRepository employeeRepository;


    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAllByOrderByLastNameAsc();
    }

    @Override
    public Employee findById(Integer id) {
        Optional<Employee> byId = employeeRepository.findById(id);
        Employee employee = null;
        if (byId.isPresent()) {
            employee = byId.get();
        } else {
            throw new RuntimeException("Employee not found");
        }
        return employee;
    }


    @Override
    @Transactional
    public Employee save(Employee employee) {
        Employee dbEmployee = employeeRepository.save(employee);
        return dbEmployee;
    }

    @Override
    @Transactional
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
