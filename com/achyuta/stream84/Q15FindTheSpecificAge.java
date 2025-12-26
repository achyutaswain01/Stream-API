package com.achyuta.stream84;

import java.util.List;

public class Q15FindTheSpecificAge {

	public static void main(String[] args) {
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.filter(emp->emp.getAge()==35)
		.forEach(System.out::println);
	}
}
