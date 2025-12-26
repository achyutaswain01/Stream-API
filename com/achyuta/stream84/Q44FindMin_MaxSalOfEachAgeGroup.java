package com.achyuta.stream84;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 *  Calculate the Salary Range (Min-Max) for Each Age Group:
//			   - Calculate the salary range (minimum and maximum) for each distinct age group.
 */
public class Q44FindMin_MaxSalOfEachAgeGroup {

	public static void main(String[] args) {
		System.err.println("******Calculate the salary range (minimum and maximum) for each distinct age group.****");
		List<Employee> list = EmployeeAdder.addDetails();
      list
		.stream()
		.collect(Collectors.groupingBy(Employee::getAge,Collectors.summarizingDouble(Employee::getSalary)))
		.forEach((age,sal)->System.out.println("Age -> "+age+" Max Salary -> "+sal.getMax()+" Min : "+sal.getMin()));
	}
}
