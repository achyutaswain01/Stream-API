package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Q13OldestEmployee {

	public static void main(String[] args) {
		List<Employee> details = EmployeeAdder.addDetails();
		System.out.println("****** Oldest Employee *****");
		Optional<Employee> max = details
		.stream()
		.max(Comparator.comparing(Employee::getAge));
		max.ifPresent(System.out::println);
		
	}
}
