package com.achyuta.stream84;

import java.util.List;
import java.util.stream.Collectors;

/*Calculate the Sum of Salaries by Gender:
//    - Calculate the sum of salaries for each gender (i.e., male and female)
//    and return a map with gender as the key and the sum of salaries as the value.
System.out.println(RED+"********* Calculate the sum of salaries for each gender**********"+RESET);
*/

public class Q16SumSalByGender {

	public static void main(String[] args) {
		System.err.println("********* Calculate the sum of salaries for each gender**********");
		List<Employee> details = EmployeeAdder.addDetails();
		details
		.stream()
		.collect(Collectors.toMap(Employee::getGender,Employee::getSalary,(e,e1)->e+e1))
		.forEach((k,v)->System.out.println(k+" : "+v));
		
	}
}
