package com.company.leaveapp.dao;

import com.company.leaveapp.entity.Employee;
import java.util.Date;
import java.util.List;

public interface LeaveRequestDAO {
    List<Employee> getEmployeesOnLeaveBetween(Date start, Date end) throws Exception;
}
