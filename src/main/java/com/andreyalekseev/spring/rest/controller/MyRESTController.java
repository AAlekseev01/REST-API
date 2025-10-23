package com.andreyalekseev.spring.rest.controller;

import com.andreyalekseev.spring.rest.entity.Employee;
import com.andreyalekseev.spring.rest.exception_handling.EmployeeIncorrectData;
import com.andreyalekseev.spring.rest.exception_handling.NoSuchEmployeeException;
import com.andreyalekseev.spring.rest.service.EmployeeSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MyRESTController {

    @Autowired
    private EmployeeSevice employeeSevice;

    @GetMapping("/employees")
    public List<Employee> showAllEmployee() {
        List<Employee> allEmployees = employeeSevice.getAllEmployees();

        return allEmployees;

    }

    @GetMapping("/employees/{id}")
    public Employee getEmployee(@PathVariable int id) {
        Employee employee = employeeSevice.getEmployee(id);
        if (employee == null) {
            throw new NoSuchEmployeeException(" There is no employee with ID = " +
                    id + " in Database");
        }
        return employee;

    }
    @PostMapping("/employees")
    public Employee addNewEmployee(@RequestBody Employee employee) {

        employeeSevice.saveEmployee(employee);
        return employee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee) {

        employeeSevice.saveEmployee(employee);
        return employee;
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {

        Employee employee = employeeSevice.getEmployee(id);
        if (employee == null) {
            throw new NoSuchEmployeeException("There is no employee with ID = " +
                    id + " in Database");
        }

        employeeSevice.deleteEmployee(id);
        return "Employee with ID = " + id + " was deleted";
    }

}
