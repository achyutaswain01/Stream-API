package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/*
 *  Find Maximum Salary:
 - Find the employee with the highest salary.
System.out.println(RED+"********Find the employee with the highest salary.********"+RESET);
 */
public class Q56MaxSalWithCollectMethod {

	public static void main(String[] args) {
		System.err.println("********Find the employee with the highest salary.********");
		List<Employee> list = EmployeeAdder.addDetails();
		Optional<Employee> collect = list
		.stream()
		.collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		collect.ifPresent(System.out::println);
		
	}
}
