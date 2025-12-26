package com.achyuta.stream84;

import java.util.List;

public class Q4MapName {

	public static void main(String[] args) {
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.map(name->name.getName())
		.forEach(System.out::println);
	}
}
