package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Find the Most Common Salary Value:
 Determine the salary value that appears most frequently 
 among the employees.
 */
public class Q69MostCommonSalary {

	public static void main(String[] args) {
		System.err.println("*******Determine the salary value that appears most frequently among the employees.********");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream()
		.collect(Collectors.groupingBy(Employee::getSalary,Collectors.counting()))
		.entrySet()
		.stream()
		.max(Map.Entry.comparingByValue())
		.ifPresent(System.out::println);
		
	}
}
