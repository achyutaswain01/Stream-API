package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/*
 *  Group Employees by Age and List Only Unique Salaries:
Group employees by age and display a list of unique salaries for each age group. */
public class Q46GroupByAgeAndListUniqueSalaries {

	public static void main(String[] args) {
		System.err.println("********Group employees by age and display a list of unique salaries for each age group.*****");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<Integer, Set<Double>> collect = list.stream()
		.collect(Collectors
				.groupingBy(Employee::getAge,
						Collectors.mapping(Employee::getSalary, Collectors.toSet())));
		collect.forEach((key,value)->System.out.println("Age : "+key +" Salary : "+value));
							
		
	}
}
