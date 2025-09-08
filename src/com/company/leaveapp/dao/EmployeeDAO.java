package com.company.leaveapp.dao;

import com.company.leaveapp.entity.Employee;

public interface EmployeeDAO {
    Employee getEmployeeById(int id) throws Exception;
}
