package com.achyuta.stream84;

import java.util.List;
import java.util.stream.Collectors;

/*
Group Employees by Age and Count:
Group employees by age and count the number of employees in each age group.
System.out.println(RED+"*******Group employees by age and count******"+RESET);

 */
public class Q35GroupElementByAgeAndCount {

	public static void main(String[] args) {
		System.err.println("*******Group employees by age and count******");
		List<Employee> list = EmployeeAdder.addDetails();
		list.stream()
		.collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()))
		.forEach((k,v)->System.out.println(k+" : "+v));
	}
}
