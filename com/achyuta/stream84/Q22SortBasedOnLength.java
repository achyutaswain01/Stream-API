package com.achyuta.stream84;
import java.util.List;
/*
 * sort Employees by Name Length:
 Sort employees by the length of their names (shortest to longest).

 */
public class Q22SortBasedOnLength {

	public static void main(String[] args) {
		System.err.println("***********Sort employees by the length of their names (shortest to longest).*******");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		
	  .sorted((e,e1)->Integer.compare(e.getName().length(), e1.getName().length()))
	  .forEach(name->System.out.println(name.getName()));
	}
}
