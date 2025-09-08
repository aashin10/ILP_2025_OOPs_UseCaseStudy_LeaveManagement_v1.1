package com.company.leaveapp.service;

import com.company.leaveapp.dao.LeaveRequestDAO;
import com.company.leaveapp.dao.LeaveRequestDAOImpl;
import com.company.leaveapp.entity.Employee;
import com.company.leaveapp.service.LeaveService;

import java.util.Date;
import java.util.List;

public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestDAO leaveRequestDAO;

    public LeaveServiceImpl() {
        this.leaveRequestDAO = new LeaveRequestDAOImpl();
    }

    @Override
    public List<Employee> getEmployeesOnLeave(Date start, Date end) throws Exception {
        return leaveRequestDAO.getEmployeesOnLeaveBetween(start, end);
    }
}
