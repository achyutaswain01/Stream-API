package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Group Employees by Age and Gender:
Group employees by both age and gender and return a multi-level 
map.

 */
public class Q29GroupEmpAgeAndGender {

	public static void main(String[] args) {
		System.err.println("********Group employees by both age and gender and return a multi-level map.*****");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<Integer, Map<String, List<Employee>>> collect = list
		.stream()
		.collect(Collectors.groupingBy(Employee::getAge,Collectors.groupingBy(Employee::getGender)));
		collect.forEach((age,map)->{
		    System.out.println("Age : " + age);
		    map.forEach((gender,emps)-> 
		        System.out.println("   " + gender + " -> " + emps));
		});

				
			
	}
}
