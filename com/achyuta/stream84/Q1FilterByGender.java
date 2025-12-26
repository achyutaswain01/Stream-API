package com.achyuta.stream84;

import java.util.List;

public class Q1FilterByGender {
	private static final String RED = "\033[1;31m"; // RED
	private static final String RESET = "\033[0m"; // Text Reset


	public static void main(String[] args) {
		System.out.println(RED+"*****Retrieve a list of all female employees********"+RESET);
		List<Employee> details = EmployeeAdder.addDetails();
		details.stream()
		.filter(gender->gender.getGender().equalsIgnoreCase("Female"))
		.forEach(System.out::println);
		
	}
}
