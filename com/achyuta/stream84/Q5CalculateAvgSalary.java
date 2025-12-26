package com.achyuta.stream84;

import java.util.List;

public class Q5CalculateAvgSalary {

	public static void main(String[] args) {
		System.err.println("***** Filter Based On Salary ******");
		List<Employee> details = EmployeeAdder.addDetails();
		details.stream()
		.mapToDouble(Employee::getSalary)
		.average()
		.ifPresent(System.out::println);
	}
}
