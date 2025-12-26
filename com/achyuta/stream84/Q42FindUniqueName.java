package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 *  Retrieve Employees with Unique Names:
//			   - Find employees with unique names (no duplicate names in the list).
 */
public class Q42FindUniqueName {

	public static void main(String[] args) {
		System.err.println("******Find employees with unique names (no duplicate names in the list).****");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<String, Long> collect = list.stream()
		.collect(Collectors.groupingBy(Employee::getName,Collectors.counting()));
		list.stream().filter(emp->collect.get(emp.getName())==1)
		.forEach(System.out::println);
		
	}
}
