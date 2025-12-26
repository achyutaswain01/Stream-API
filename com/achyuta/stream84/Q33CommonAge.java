package com.achyuta.stream84;

import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

/*
 * Find the Most Common Age Among Employees:
//			   - Determine the age that is most common among the employees.

 */
public class Q33CommonAge {

	public static void main(String[] args) {
		System.err.println("******Determine the age that is most common among the employees.******");
		List<Employee> list = EmployeeAdder.addDetails();
		 Integer commonAge = list.stream()
		.collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()))//grouping by age and counting the age occur
		.entrySet()//convert map to set 
		.stream()//re call the stream
		.max(Map.Entry.comparingByValue())//find the  the max 
		.map(Map.Entry::getKey).orElse(0);
		 System.out.println(commonAge);
		
		
		
		
		
		
	}
}
