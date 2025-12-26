package com.achyuta.stream84;

import java.util.stream.Collectors;

//
//58. Count Male Employees:
//- Count the number of male and female employees.
public class Q58NoOfMaleAndFemale {

	public static void main(String[] args) {
		System.err.println("****Count the number of male and female employees.*****");
		EmployeeAdder.addDetails()
		.stream()
		
		.collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()))
		.forEach((k,v)->System.out.println(k+"->"+v));
	}
}
