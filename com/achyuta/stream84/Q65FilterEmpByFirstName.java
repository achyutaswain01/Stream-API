package com.achyuta.stream84;

/*
 * Filter Employees by First Name Initial:
//			   - Retrieve employees whose first name starts with a specific initial (e.g., 'E').

 */
public class Q65FilterEmpByFirstName {

	public static void main(String[] args) {

//			   - Retrieve employees whose first name starts with a specific initial (e.g., 'E').
		System.out.println("**********Retrieve employees whose first name starts with a specific initial *******");
		EmployeeAdder.addDetails().stream().filter(e -> e.getName().startsWith("E")).forEach(System.out::println);

	}
}
