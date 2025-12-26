package com.achyuta.stream84;

import java.util.List;
import java.util.stream.Stream;

/*
 * Find the Highest Salary Among Female Employees:
//			   - Find the highest salary among female employees.
 */
public class Q28FindMaxSalOnFemaleEmp {
public static void main(String[] args) {
	System.err.println("******Find the highest salary among female employees.");
	List<Employee> list = EmployeeAdder.addDetails();
Stream<Employee> limit = list
	.stream()
	.filter(emp->emp.getGender().equalsIgnoreCase("female"))
	 .sorted((e1,e2)->Double.compare(e2.getSalary(), e1.getSalary()))
	 .limit(1);
    limit.forEach(System.out::println);
	
}
}
