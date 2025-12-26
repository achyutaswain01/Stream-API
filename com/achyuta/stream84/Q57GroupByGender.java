package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * roup Employees by Gender:
//			   - Group employees by gender
//			   and return a map with gender as the key and a list of employees as the value.
		System.out.println(RED+"*********return a map with gender as the key and a list of employees*****"+RESET);

 */
public class Q57GroupByGender {

	public static void main(String[] args) {
		System.err.println("*********return a map with gender as the key and a list of employees*********");
		Map<String, List<Employee>> collect = EmployeeAdder.addDetails().stream()
		.collect(Collectors.groupingBy(Employee::getGender));
		collect.forEach((k,v)->System.out.println("Key -> "+k+"-> Value is List ->"+v));
	
	}
}
