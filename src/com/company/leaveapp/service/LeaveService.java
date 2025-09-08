package com.company.leaveapp.service;

import com.company.leaveapp.entity.Employee;
import java.util.Date;
import java.util.List;

public interface LeaveService {
    List<Employee> getEmployeesOnLeave(Date start, Date end) throws Exception;
}
