package com.achyuta.stream84;

import java.util.List;

public class Q3FilterSalary {
	//Filter based on salary greater than 50000
	//private static final String RED = "\033[1;31m"; // RED
	//private static final String RESET = "\033[0m";
	public static void main(String[] args) {
		System.err.println("***** Filter Based On Salary ******");
		List<Employee> details = EmployeeAdder.addDetails();
		details.stream()
		.filter(emp->emp.getSalary()>50000)
		.forEach(System.out::println);
	}
}
