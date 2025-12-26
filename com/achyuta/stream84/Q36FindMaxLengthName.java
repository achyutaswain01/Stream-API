package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

/*
 * Find the Employee with the Longest Name:
//			   - Find the employee with the longest name.

 */
public class Q36FindMaxLengthName {

	public static void main(String[] args) {
		System.err.println("********Find the employee with the longest name.****");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.max(Comparator.comparingInt(emp->emp.getName().length()))
		.ifPresent(System.out::println);
		
		
	}
}
