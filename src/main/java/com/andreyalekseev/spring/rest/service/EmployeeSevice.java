package com.andreyalekseev.spring.rest.service;

import com.andreyalekseev.spring.rest.entity.Employee;

import java.util.List;

public interface EmployeeSevice {
    public List<Employee> getAllEmployees();

    public void saveEmployee(Employee employee);

    public Employee getEmployee(int id);

    public void deleteEmployee(int id);
}
