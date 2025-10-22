package com.codegnan.dao;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.util.DbConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    @Override
    public void save(employee employee) {
        String sql = "INSERT INTO employees(id,name,department,salary) VALUES(?,?,?,?)";
        try (Connection con = dbConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, employee.getId());
            pst.setString(2, employee.getName());
            pst.setString(3, employee.getDepartment());
            pst.setDouble(4, employee.getSalary());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<employee> findAll() {
        List<employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection con = dbConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                employee emp = new employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );
                employees.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    @Override
    public employee findById(int id) throws employeeNotFoundException {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection con = dbConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        throw new employeeNotFoundException("Employee with id " + id + " not found");
    }

    @Override
    public void update(employee employee) throws employeeNotFoundException {
        String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";
        try (Connection con = dbConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, employee.getName());
            pst.setString(2, employee.getDepartment());
            pst.setDouble(3, employee.getSalary());
            pst.setInt(4, employee.getId());
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected == 0) {
                throw new employeeNotFoundException("Employee with id " + employee.getId() + " not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteById(int id) throws employeeNotFoundException {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection con = dbConnectionUtil.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected == 0) {
                throw new employeeNotFoundException("Employee with id " + id + " not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}