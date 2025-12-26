package com.achyuta.stream84;

import java.util.List;

public class Q12SortBySalaryDesc {

	public static void main(String[] args) {
		System.err.println("******   Salary Descending *****");
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.sorted((e1,e2)->Double.compare(e2.getSalary(), e1.getSalary()))
		.forEach(System.out::println);
		
	}
}
