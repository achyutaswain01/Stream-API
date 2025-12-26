package com.achyuta.stream84;

import java.util.List;


/*
 *  Find the Top N Highest Paid Employees:
 - Find the top N employees with the highest salaries.
 */
public class Q19HighestPaidEmployee {

	public static void main(String[] args) {
		System.err.println("*******Find the top N employees with the highest salaries.********");
		List<Employee> list = EmployeeAdder.addDetails();
		 list
		.stream()
		.sorted((emp,emp1)->Double.compare(emp1.getSalary(),emp.getSalary()))
		.limit(4)
		.forEach(System.out::println);
		
		
	}
}
