package com.achyuta.stream84;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

/*
 *  Group Employees by Age Range:
//			   - Group employees into custom
//			   age ranges (e.g., 20-29, 30-39, etc.) and
//			   return a map with the age range as the key and a list of employees as the value.
 * 
 */
public class Q23GroupingByAgeCategory {

	public static void main(String[] args) {
		System.err.println("*********Group employees into custom age ranges (e.g., 20-29, 30-39, etc.)*********");
		List<Employee> list = EmployeeAdder.addDetails();
		Map<String, List<Employee>> map = list
		.stream()
		.collect(Collectors.groupingBy(emp->{
			  int age = emp.getAge();
			  if(age>20 && age<=29) {
				  return "20-29";
				  
			  }
			  else if(age>30 && age<=39) {
				  return "30-39";
			  }
			  else {
				  return "40+";
			  }
		}));
		
		Set<Entry<String, List<Employee>>> entrySet = map.entrySet();
		Iterator<Entry<String, List<Employee>>> iterator = entrySet.iterator();
		while(iterator.hasNext()) {
			Entry<String, List<Employee>> next = iterator.next();
			System.out.println(next.getKey()+" : "+next.getValue());
		}
		
	}
}
