package ems_applications.operations;

import ems_applications.model.Employee;
import ems_applications.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Curd_operations {

    public boolean addEmployee(Employee employee) {

        String sql ="INSERT INTO employee(name,email,salary,department) VALUES(?,?,?,?)";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setDouble(3, employee.getSalary());
            ps.setString(4, employee.getDepartment());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employee";

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary"),
                        rs.getString("department")
                );

                employees.add(emp);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return employees;
    }

    public Employee getEmployeeById(int id) {

        String sql = "SELECT * FROM employee WHERE id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary"),
                        rs.getString("department")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateEmployee(Employee employee) {

        String sql =
                "UPDATE employee SET name=?,email=?,salary=?,department=? WHERE id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setDouble(3, employee.getSalary());
            ps.setString(4, employee.getDepartment());
            ps.setInt(5, employee.getId());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteEmployee(int id) {

        String sql = "DELETE FROM employee WHERE id=?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}