package com.company.leaveapp.utility;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.company.leaveapp.entity.Employee;
import com.company.leaveapp.service.LeaveServiceImpl;

public class DateUtil {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public static Date parseDate(String dateStr) throws ParseException {
        return sdf.parse(dateStr);
    }

    public static String formatDate(Date date) {
        return sdf.format(date);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start date (yyyy-MM-dd): ");
        Date start = parseDate(sc.nextLine());

        System.out.print("Enter end date (yyyy-MM-dd): ");
        Date end = parseDate(sc.nextLine());

        LeaveServiceImpl leaveService = new LeaveServiceImpl();
        List<Employee> employees = leaveService.getEmployeesOnLeave(start, end);

        System.out.println("\nEmployees on Leave:");
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("%-15s %-15s %-15s %-12s %-12s %-15s%n",
                "First Name", "Last Name", "City", "Start Date", "End Date", "Leave Type");
        System.out.println("-------------------------------------------------------------------------------------------");

        if (employees.isEmpty()) {
            System.out.println("No employees found on leave in the given period.");
        } else {
            for (Employee emp : employees) {
                System.out.printf("%-15s %-15s %-15s %-12s %-12s %-15s%n",
                        emp.getFirstName(),
                        emp.getLastName(),
                        emp.getCity(),
                        formatDate(emp.getStartDate()),
                        formatDate(emp.getEndDate()),
                        emp.getLeaveType());
            }
        }
        System.out.println("------------------------------------------------------------------------------------------");


    }
}
