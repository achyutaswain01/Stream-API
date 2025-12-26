package com.achyuta.stream84;

import java.util.List;

/*
 *  Retrieve Distinct Age Values:
//  - Get a list of distinct ages of all employees.

 */
public class Q20DistinctAge {

	public static void main(String[] args) {
		System.err.println("*********Get a list of distinct ages of all employees.*********");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream()
		
		.map(age->age.getAge())
		.distinct()
		.forEach(System.out::println);
	}
}
