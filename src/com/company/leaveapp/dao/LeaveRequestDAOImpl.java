package com.company.leaveapp.dao;

import com.company.leaveapp.dao.LeaveRequestDAO;
import com.company.leaveapp.dbconnection.DBConnection;
import com.company.leaveapp.entity.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LeaveRequestDAOImpl implements LeaveRequestDAO {

    @Override
    public List<Employee> getEmployeesOnLeaveBetween(Date start, Date end) throws Exception {
        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT e.id, e.first_name, e.last_name, e.city, " +
                     "lr.start_date, lr.end_date, lt.type AS leave_type " +
                     "FROM leaverequest lr " +
                     "JOIN employee e ON lr.employee_id = e.id " +
                     "JOIN leavetype lt ON lr.leavetype_id = lt.id " +
                     "WHERE lr.start_date >= ? AND lr.end_date <= ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(start.getTime()));
            ps.setDate(2, new java.sql.Date(end.getTime()));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Employee emp = new Employee();
                    emp.setId(rs.getInt("id"));
                    emp.setFirstName(rs.getString("first_name"));
                    emp.setLastName(rs.getString("last_name"));
                    emp.setCity(rs.getString("city"));
                    emp.setStartDate(rs.getDate("start_date"));
                    emp.setEndDate(rs.getDate("end_date"));
                    emp.setLeaveType(rs.getString("leave_type"));

                    employees.add(emp);
                }
            }
        }
        return employees;
    }
}
