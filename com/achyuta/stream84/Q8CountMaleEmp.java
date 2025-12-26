package com.achyuta.stream84;

import java.util.List;

public class Q8CountMaleEmp {

	public static void main(String[] args) {
		System.err.println("**** Counting Male Employees ****");
		List<Employee> details = EmployeeAdder.addDetails();
	Long counts=	details
		.stream()
		.filter(gender->gender.getGender().equalsIgnoreCase("Male"))
		.count();
	System.out.println("Male Employees are : "+counts);
	}
}
