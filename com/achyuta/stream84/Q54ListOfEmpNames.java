package com.achyuta.stream84;

import java.util.List;

/*
 * Create a list of employee names (Strings).
 */
public class Q54ListOfEmpNames {

	public static void main(String[] args) {
		System.err.println("******Create a list of employee names (Strings).******");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream().map(e->e.getName()).toList()
		.forEach(System.out::println);
	}
}
