package com.elsherbeny.cruddemo.controller;

import com.elsherbeny.cruddemo.entity.Employee;
import com.elsherbeny.cruddemo.service.EmployeeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeServices employeeServices;

    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<Employee> employees = employeeServices.findAll();

        model.addAttribute("employees", employees);
        return "employees/list-employees";
    }


    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model) {
        Employee employee = new Employee();
        model.addAttribute("employee", employee);

        return "employees/employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        employeeServices.save(employee);
        return "redirect:/employees/list";
    }

    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("employeeId") Integer id, Model model) {
        Employee employee = employeeServices.findById(id);
        model.addAttribute("employee", employee);
        return "employees/employee-form";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("employeeId") Integer id) {
        employeeServices.deleteEmployee(id);

        return "redirect:/employees/list";
    }
}
