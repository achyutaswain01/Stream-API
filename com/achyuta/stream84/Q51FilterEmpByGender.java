package com.achyuta.stream84;

import java.util.List;

/*
 * Filter Employees by Gender:
Retrieve a list of all female employees.
System.out.println(RED+"****** Retrieve a list of all female employees.****"+RESET);
 */
public class Q51FilterEmpByGender {

	public static void main(String[] args) {
		System.err.println("****** Retrieve a list of all female employees.******");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream()
		.filter(e->e.getGender().equals("Female")).toList()
		.forEach(System.out::println);
	}
}
