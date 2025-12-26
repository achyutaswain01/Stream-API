package com.achyuta.stream84;

import java.util.List;

/*
 * 
 *  Find Employees with Names Starting with "J":
		    - Find all employees whose names start with the letter "E."

 */
public class Q17EmpNameStartWith {

	public static void main(String[] args) {
		System.err.println("*********Find all employees whose names start with the letter J******");
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.filter(emp->emp.getName().startsWith("A"))
		.forEach(System.out::println);
	}
}
