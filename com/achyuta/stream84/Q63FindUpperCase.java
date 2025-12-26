package com.achyuta.stream84;
/*
 * Find the Names of Employees in Uppercase:
//			   - Get a list of employee names in uppercase.
		System.out.println(RED+"******Get a list of employee names in uppercase.******"+RESET);

 */
public class Q63FindUpperCase {

	public static void main(String[] args) {
		System.err.println("******Get a list of employee names in uppercase.******");
		EmployeeAdder.addDetails()
		.stream()
		.filter(k->k.getName().equals(k.getName().toUpperCase()))
		.forEach(System.out::println);

	}
}
