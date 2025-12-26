package com.achyuta.stream84;

import java.util.List;

/*
 * 5. Calculate Average Salary:
//		   - Calculate the average salary of all employees.
 */
public class Q55AvgSalOfAllEmps {

	public static void main(String[] args) {
		System.err.println("*********Calculate the average salary of all employees.****");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream().mapToDouble(Employee::getSalary)
		.average().ifPresent(System.out::println);
	}
}
