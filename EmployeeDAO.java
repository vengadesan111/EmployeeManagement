package in.kce.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.util.DBUtil;
public class EmployeeDAO {
    // Store Employee
    public boolean saveEmployee(Employee employee) {
        Connection connection = DBUtil.getConnection();
        String query = "insert into employee2 values(?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getEmpName());
            ps.setString(3, employee.getDesignation());
            int row = ps.executeUpdate();
            return row > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // Update Employee
    public boolean updateEmployee(Employee employee) {
        Connection connection = DBUtil.getConnection();
        String query = "update employee2 set empName=?, designation=? where empId=?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getDesignation());
            ps.setInt(3, employee.getEmpId());
            int row = ps.executeUpdate();
            return row > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // Delete Employee
    public boolean deleteEmployee(int empId) {
        Connection connection = DBUtil.getConnection();
        String query = "delete from employee2 where empId=?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, empId);
            int row = ps.executeUpdate();
            return row > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    // Fetch One Employee
    public Employee getEmployee(int empId) {
        Connection connection = DBUtil.getConnection();
        String query = "select * from employee2 where empId=?";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Employee employee = new Employee();
                employee.setEmpId(rs.getInt("empId"));
                employee.setEmpName(rs.getString("empName"));
                employee.setDesignation(rs.getString("designation"));
                return employee;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    // Fetch All Employees
    public ArrayList<Employee> getAllEmployees() {
        Connection connection = DBUtil.getConnection();
        ArrayList<Employee> employeeList = new ArrayList<>();
        String query = "select * from employee2";
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setEmpId(rs.getInt("empId"));
                employee.setEmpName(rs.getString("empName"));
                employee.setDesignation(rs.getString("designation"));
                employeeList.add(employee);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employeeList;
    }
}