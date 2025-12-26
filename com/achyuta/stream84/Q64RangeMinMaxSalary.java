package com.achyuta.stream84;

import java.util.Comparator;
import java.util.stream.Collectors;

/*
 * Calculate the Salary Range (Min-Max) for Each Age Group:
Calculate the salary range (minimum and maximum) for each distinct age group.
 */
public class Q64RangeMinMaxSalary {

	public static void main(String[] args) {
		System.err.println("*******Calculate the salary range (minimum and maximum) for each distinct age group.******");
		EmployeeAdder.addDetails()
		.stream()
		.sorted((e1,e2)->Double.compare(e2.getSalary(), e1.getSalary()))
		.limit(2)
		.skip(1)
		.forEach(System.out::println);
	}
}
