package com.achyuta.stream84;

import java.util.stream.Collectors;

/*
 *  Find Employees with the Same Salary:
//			   - Identify and display employees who have the same salary.

 */
public class Q67FindEmpWithSameSal {

	public static void main(String[] args) {
		System.err.println("********Identify and display employees who have the same salary.****");
		EmployeeAdder.addDetails()
		.stream()
		.collect(Collectors.groupingBy(Employee::getSalary))
		.entrySet()
		.stream()
		.filter(k->k.getValue().size()>1)
		.forEach(k->System.out.println(k.getKey()+" - >"+k.getValue()));
	}
}
