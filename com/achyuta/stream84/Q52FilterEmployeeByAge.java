
package com.achyuta.stream84;

import java.util.List;

/* Filter Employees by Age:
Get a list of employees older than 30 years.
System.out.println(RED+"*************Get a list of employees older than 30 years.********"+RESET);
 * 
 */
public class Q52FilterEmployeeByAge {

	public static void main(String[] args) {
		System.err.println("*************Get a list of employees older than 30 years.********");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream().filter(e->e.getAge()>30)
		.forEach(System.out::println);
	}
}
