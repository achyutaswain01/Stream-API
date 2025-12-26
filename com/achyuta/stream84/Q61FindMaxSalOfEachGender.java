package com.achyuta.stream84;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/*
 * Find the Employee with the Highest Salary in Each Gender:
	   - Find the employee with the highest salary for each gender (male and female).
		System.out.println(RED+"*******Find the employee with the highest salary for each gender (male and female).*****"+RESET);

 */
public class Q61FindMaxSalOfEachGender {

	public static void main(String[] args) {
		System.out.println("*******Find the employee with the highest salary for each gender (male and female).*****");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<String, Optional<Employee>> collect = list
		.stream()
		.collect(Collectors.groupingBy(Employee::getGender,Collectors.maxBy((e1,e2)->Double.compare(e1.getSalary(), e2.getSalary()))));
	     collect.forEach((k,v)->System.out.println("Gender : "+k+" -> Highest Salary: "+v));	
	}
}
