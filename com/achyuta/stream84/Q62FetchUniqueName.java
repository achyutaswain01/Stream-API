package com.achyuta.stream84;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Retrieve Employees with Unique Names:
Find employees with unique names (no duplicate names in the list).


 */
public class Q62FetchUniqueName {

	public static void main(String[] args) {
		List<Employee> list = EmployeeAdder.addDetails();
		System.out.println("*******Find employees with unique names (no duplicate names in the list).******");
		
		list
		.stream()
		.collect(Collectors.groupingBy(Employee::getName,Collectors.counting()))
		.entrySet()
		.stream()
		.filter(k->k.getValue()==1)
		.forEach(k->System.out.println(k.getKey()));
		
	}
}
