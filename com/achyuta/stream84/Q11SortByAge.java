package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

public class Q11SortByAge {

	public static void main(String[] args) {
		List<Employee> details = EmployeeAdder.addDetails();
		details.stream()
	   .sorted(Comparator.comparing(Employee::getAge))
	   .forEach(System.out::println);
	}
}
