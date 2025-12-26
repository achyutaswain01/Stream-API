package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;

/*
 *  Find the Youngest Female Employee:
//			   - Find the youngest female employee.
 */
public class Q26FindYoungestFemaleEmp {

	public static void main(String[] args) {
		System.err.println("**********Find the youngest female employee.**********");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getGender().equalsIgnoreCase("female") )
		.min(Comparator.comparingInt(Employee::getAge))
		
		.ifPresent(emp->System.out.println("Name : "+emp.getName()+" -> Age : "+emp.getAge()+" -> Gender : "+emp.getGender()));
	}
}
