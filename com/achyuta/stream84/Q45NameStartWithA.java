package com.achyuta.stream84;

import java.util.List;

/*
 * Filter Employees by First Name Initial:
   Retrieve employees whose first name starts with a specific initial (e.g., 'A').
 */
public class Q45NameStartWithA {

	public static void main(String[] args) {
		System.err.println("********Retrieve employees whose first name starts with a specific initial (e.g., 'E').******");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getName().startsWith("A"))
		.forEach(System.out::println);
	}
}
