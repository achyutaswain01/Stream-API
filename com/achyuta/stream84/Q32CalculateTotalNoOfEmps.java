package com.achyuta.stream84;

import java.util.List;

/*
 * Calculate the Total Number of Employees:
//			   - Determine the total count of employees.
 */
public class Q32CalculateTotalNoOfEmps {

	public static void main(String[] args) {
		System.err.println("******** Determine the total count of employees.*******");
		List<Employee> list = EmployeeAdder.addDetails();
		long count = list
		.stream()
		.count();
		System.out.println("Total Number of employees : "+count);
	}
}
