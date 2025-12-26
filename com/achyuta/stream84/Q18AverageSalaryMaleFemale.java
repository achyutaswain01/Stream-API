package com.achyuta.stream84;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 *  Calculate the Average Salary for Male and Female Employees:
   - Calculate the average salary separately for male
	    and female employees and return a map with gender	    		
	    as the key and the average salary as the value.
 * 
 */
public class Q18AverageSalaryMaleFemale {

	public static void main(String[] args) {
		System.err.println("**********Calculate the average salary separately for male and female*********");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<String, Double> collect = list
		.stream()
		.collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingDouble(Employee::getSalary)));
		collect.forEach((k,v)->System.out.println(k+" -> "+v));
		
		
	}
}
