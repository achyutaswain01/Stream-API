package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

/*
 * Find the Three Lowest-Paid Employees:
 Find and display the names of the three employees with the 
lowest salaries.
 */
public class Q21Lowest3EmpSalary {

	public static void main(String[] args) {
		System.err.println("*******Find and display the names of the three employees with the lowest salaries.********");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.sorted(Comparator.comparingDouble(Employee::getSalary))
		.limit(3)
		.map(emp->emp.getSalary()+" ->  "+emp.getName())
		.forEach(System.out::println);
	}
}
