package com.achyuta.stream84;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/*Retrieve the Names of Employees in Reverse Order:
- Get a list of employee names in reverse order
 (from the last employee to the first).
 * 
 */
public class Q27RetrieveNameInReverseOrder {

	public static void main(String[] args) {
		System.err.println("******Get a list of employee names in reverse order*******");
		List<Employee> list = EmployeeAdder.addDetails();
		List<String> collect = list.stream().map(k->k.getName()).collect(Collectors.toList());
		Collections.reverse(collect);
		System.out.println(collect);
	}
}
