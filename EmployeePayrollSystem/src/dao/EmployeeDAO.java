package dao;

import model.Employee;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO employees(name, department, basic_salary, email) VALUES (?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getBasicSalary());
            ps.setString(4, emp.getEmail());
            ps.executeUpdate();

            System.out.println("Employee inserted in DB.");

        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM employees";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("basic_salary"),
                        rs.getString("email")
                ));
            }
        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }

        return list;
    }
}
