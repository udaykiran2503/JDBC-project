package com.codegnan.dao;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import java.util.List;

public interface EmployeeDao {
    void save(Employee employee);

    List<Employee> findAll();

    Employee findById(int id) throws EmployeeNotFoundException;

    void update(Employee employee) throws EmployeeNotFoundException;

    void deleteById(int id) throws EmployeeNotFoundException;

}
