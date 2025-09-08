package com.company.leaveapp.dao;

//import com.company.leaveapp.dao.EmployeeDAO;
import com.company.leaveapp.dbconnection.DBConnection;
import com.company.leaveapp.entity.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public Employee getEmployeeById(int id) throws Exception {
        Employee emp = null;
        String sql = "SELECT id, first_name, last_name, city FROM employee WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    emp = new Employee();
                    emp.setId(rs.getInt("id"));
                    emp.setFirstName(rs.getString("first_name"));
                    emp.setLastName(rs.getString("last_name"));
                    emp.setCity(rs.getString("city"));
                }
            }
        }
        return emp;
    }
}
