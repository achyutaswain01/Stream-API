package com.achyuta.stream84;

import java.util.stream.Collector;
import java.util.stream.Collectors;

/*
 * Sum of All Salaries:
  - Calculate the total sum of salaries for all employees.
 */
public class Q59SumOfAllSalaries {

	public static void main(String[] args) {
		System.err.println("******Calculate the total sum of salaries for all employees.*****");
		Double collect = EmployeeAdder.addDetails()
		.stream()
		.collect(Collectors.summingDouble(Employee::getSalary));
		System.out.println(collect);
	}
}
