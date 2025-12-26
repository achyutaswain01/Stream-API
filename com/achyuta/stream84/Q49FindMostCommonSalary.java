package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

/*
 *  Find the Most Common Salary Value:
 Determine the salary value that appears most frequently among the employees.
 */
public class Q49FindMostCommonSalary {

	public static void main(String[] args) {
		System.err.println("************Determine the salary value that appears most frequently among the employees.********");
		List<Employee> list = EmployeeAdder.addDetails();
		 Optional<Entry<Double, Long>> max = list
		.stream()
		.collect(Collectors.groupingBy(Employee::getSalary,Collectors.counting()))
		.entrySet()
		.stream()
		.max(Map.Entry.comparingByValue());
		 max.ifPresent(System.out::println);
		
	}
}
