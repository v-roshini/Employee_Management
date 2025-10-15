package net.javaguides.registration.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import net.javaguides.registration.model.Employee;

public class EmployeeDao {

    private static final String URL = "jdbc:mysql://localhost:3306/ems_db?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "rose";

    // ✅ SQL Queries
    private static final String INSERT_SQL =
        "INSERT INTO employees (name, role, salary, department) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL =
        "SELECT * FROM employees";
    private static final String SELECT_BY_ID_SQL =
        "SELECT * FROM employees WHERE id = ?";
    private static final String UPDATE_SQL =
        "UPDATE employees SET name=?, role=?, salary=?, department=? WHERE id=?";
    private static final String DELETE_SQL =
        "DELETE FROM employees WHERE id=?";
    private static final String SEARCH_SQL =
        "SELECT * FROM employees WHERE name LIKE ? OR department LIKE ? OR role LIKE ?";

    // ✅ Load MySQL driver once when class loads
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    // ✅ Insert new employee
    public void insertEmployee(Employee emp) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getRole());
            ps.setBigDecimal(3, emp.getSalary());
            ps.setString(4, emp.getDepartment());
            ps.executeUpdate();

            System.out.println("✅ Employee inserted: " + emp.getName());

        } catch (SQLException e) {
            System.err.println("❌ Error inserting employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Retrieve all employees
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee emp = extractEmployee(rs);
                list.add(emp);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching employees: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Retrieve employee by ID
    public Employee getEmployeeById(int id) {
        Employee emp = null;
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    emp = extractEmployee(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching employee by ID: " + e.getMessage());
            e.printStackTrace();
        }
        return emp;
    }

    // ✅ Update employee details
    public void updateEmployee(Employee emp) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getRole());
            ps.setBigDecimal(3, emp.getSalary());
            ps.setString(4, emp.getDepartment());
            ps.setInt(5, emp.getId());
            ps.executeUpdate();

            System.out.println("✅ Employee updated: " + emp.getName());

        } catch (SQLException e) {
            System.err.println("❌ Error updating employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Delete employee by ID
    public void deleteEmployee(int id) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("🗑 Employee deleted with ID: " + id);

        } catch (SQLException e) {
            System.err.println("❌ Error deleting employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ Search employees by name / department / role
    public List<Employee> searchEmployees(String keyword) {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(SEARCH_SQL)) {

            String searchTerm = "%" + keyword + "%";
            ps.setString(1, searchTerm);
            ps.setString(2, searchTerm);
            ps.setString(3, searchTerm);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Employee emp = extractEmployee(rs);
                    list.add(emp);
                }
            }

            System.out.println("🔍 Search completed for keyword: " + keyword);

        } catch (SQLException e) {
            System.err.println("❌ Error searching employees: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Helper method to map ResultSet to Employee object
    private Employee extractEmployee(ResultSet rs) throws SQLException {
        Employee emp = new Employee();
        emp.setId(rs.getInt("id"));
        emp.setName(rs.getString("name"));
        emp.setRole(rs.getString("role"));
        emp.setSalary(rs.getBigDecimal("salary"));
        emp.setDepartment(rs.getString("department"));
        return emp;
    }
}
