package com.achyuta.stream84;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/*
 * 
//		66. Group Employees by Age and List Only Unique Salaries:
//			   - Group employees by age and display a list of unique salaries for each age group.
/// */
public class Q66GroupEmpByAngeAndFindUniqueSal {

	public static void main(String[] args) {
		System.err.println(
				"*******Group employees by age and display a list of unique salaries for each age group.******");
		Map<Integer, Set<Double>> collect = EmployeeAdder.addDetails().stream().collect(
				Collectors.groupingBy(Employee::getAge, Collectors.mapping(Employee::getSalary, Collectors.toSet())));
		collect.forEach((k, v) -> System.out.println(k + "->" + v));
	}
}
