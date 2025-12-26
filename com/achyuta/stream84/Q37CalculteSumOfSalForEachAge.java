package com.achyuta.stream84;

import java.util.List;
import java.util.stream.Collectors;

/*
 *  Calculate the Sum of Salaries for Each Age:
 Calculate the sum of salaries for each distinct age in a map.

 */
public class Q37CalculteSumOfSalForEachAge {

	public static void main(String[] args) {
		System.err.println("***********Calculate the sum of salaries for each distinct age in a map*******");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.collect(Collectors.groupingBy(Employee::getAge,Collectors.summingDouble(Employee::getSalary)))
	    .forEach((key,value)->System.out.println(key+" : "+value));
	}
}
