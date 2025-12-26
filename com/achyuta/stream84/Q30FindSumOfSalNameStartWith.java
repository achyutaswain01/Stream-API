package com.achyuta.stream84;

import java.util.List;

/*
 * Find the Sum of Salaries for Employees with Names Containing "Smith":
- Calculate the sum of salaries for employees whose names contain the 
substring "Smith."
 */
public class Q30FindSumOfSalNameStartWith {

	public static void main(String[] args) {
		System.err.println("\"******* Calculate the sum of salaries for employees whose names contain the substring Smith***\"");
		List<Employee> list = EmployeeAdder.addDetails();
		double sum = list
		.stream()
		.filter(emp->emp.getName().contains("Smith"))
		.mapToDouble(Employee::getSalary)
		.sum();
		System.out.println("The sum of Employees whose name containing (smith): "+sum);
	}
}
