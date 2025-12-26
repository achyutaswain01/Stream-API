package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Q7GroupBasedOnGender {

	public static void main(String[] args) {
		System.err.println("**** Group Based on Gender ****");
		List<Employee> details = EmployeeAdder.addDetails();
		Map<String, List<Employee>> collect = details
		.stream()
		.collect(Collectors.groupingBy(Employee::getGender));
		collect.forEach((k,v)->System.out.println("Gender : "+k+" : Values : "+v));
	
	}
}
