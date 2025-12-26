package com.achyuta.stream84;

import java.util.List;

/*
 * Filter Employees by Salary:
Find employees with a salary greater than $50,000.
System.out.println(RED+"******Find employees with a salary greater than $50,000.******"+RESET);
 */
public class Q53FilterEmpBySal {

	public static void main(String[] args) {
		System.err.println("******Find employees with a salary greater than $50,000.******");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getSalary()>50000).forEach(System.out::println);
	}
}
