package com.achyuta.stream84;

import java.util.List;

public class Q9SumSalaries {

	public static void main(String[] args) {
		System.err.println("**** Sum of Salaries ****");
		List<Employee> details = EmployeeAdder.addDetails();
		double sum = details
		.stream()
		.mapToDouble(emp->emp.getSalary())
		.sum();
		System.out.println("Sum of Salary is : "+sum);
	
		
	}
}
