package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

public class Q6MaxSalary {

	public static void main(String[] args) {
		System.err.println("**** Max Salary ****");
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.max(Comparator.comparingDouble(Employee::getSalary))
		.ifPresent(System.out::println);
	}
}
