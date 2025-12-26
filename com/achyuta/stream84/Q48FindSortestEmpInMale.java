package com.achyuta.stream84;

import java.util.List;
import java.util.Optional;


/*Find the Employee with the Shortest Name Among Male Employees:
Find the male employee with the shortest name.
System.out.println(RED+"******Find the male employee with the shortest name.******"+RESET);
 * 
 */
public class Q48FindSortestEmpInMale {

	public static void main(String[] args) {
		System.err.println("******Find the male employee with the shortest name.******");
		List<Employee> list = EmployeeAdder.addDetails();
		Optional<Employee> min = list
		.stream()
		.filter(e->e.getGender().equalsIgnoreCase("Male"))
		.min((a,b)->Integer.compare(a.getName().length(), b.getName().length()));
		min.ifPresent(emp->System.out.println(emp));
		
		
	}
}
