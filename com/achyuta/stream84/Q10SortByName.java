package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

public class Q10SortByName {

	public static void main(String[] args) {
		System.err.println("***** Sort Based on Name *****");
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.sorted(Comparator.comparing(Employee::getName))
		.forEach(System.out::println);
	}
}
