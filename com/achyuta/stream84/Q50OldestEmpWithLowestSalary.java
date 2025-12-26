/*
Find the Oldest Employee with the Lowest Salary:
 Find the oldest employee with the lowest salary. */
package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;


public class Q50OldestEmpWithLowestSalary {

	public static void main(String[] args) {
		System.err.println("*******Find the oldest employee with the lowest salary.******");
		List<Employee> list = EmployeeAdder.addDetails();
		Employee employee6 = list.stream()
				
				.filter(k-> k.getAge()==list.stream().mapToInt(Employee::getAge).max().orElseThrow())
				.min(Comparator.comparingDouble(Employee::getSalary)).get();
				System.out.println(employee6);

		
	
	}
}
