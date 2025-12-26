package com.achyuta.stream84;

import java.util.List;

/*
 * Find Employees Whose Names Contain More Than One Word:
//			   - Retrieve employees whose names consist of more than one word.

 */
public class Q39FindEmpWhichNameContainsLenMorethan1 {

	public static void main(String[] args) {
		System.err.println("***********Retrieve employees whose names consist of more than one word.*****");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getName().length()>1)
		.forEach(emp->System.out.println(emp.getName()));
	}
}
