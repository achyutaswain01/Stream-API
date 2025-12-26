package com.achyuta.stream84;

import java.util.List;

/*
 * Find the Names of Employees in Uppercase:
 Get a list of employee names in uppercase.

 */
public class Q43EmpNamesWithUpperCase {

	public static void main(String[] args) {
		System.err.println("*******Get a list of employee names in uppercase.*****");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getName().equals(emp.getName().toUpperCase()))
		.forEach(System.out::println);
	}
}
