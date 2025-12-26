package com.achyuta.stream84;

import java.util.Comparator;
import java.util.stream.Stream;

/*Sort Employees by Name:
//			   - Sort the employees by their names in alphabetical order.
 * 
 */
public class Q60SortNameByAlpha {

	public static void main(String[] args) {
		System.err.println("****** Sort the employees by their names in alphabetical order.******");
		Stream<Employee> sorted = EmployeeAdder.addDetails()
		.stream()
		.sorted(Comparator.comparing(Employee::getName));
		sorted.forEach(k->System.out.println(k.getName()));
	}
}
