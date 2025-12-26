package com.achyuta.stream84;

import java.util.Comparator;

import java.util.List;


/*
 * Find the Median Salary:
Calculate the median salary of all employees.
 */
public class Q34MedianSalary {

	public static void main(String[] args) {
		System.err.println("********Calculate the median salary of all employees.******");
		List<Employee> list = EmployeeAdder.addDetails();
		int size = list.size();
		System.out.println("Size of the list : "+size);
		 List<Employee> list2 = list
		.stream()
		.sorted(Comparator.comparing(Employee::getSalary)).toList();
		if(size%2==0) {
			double salary = list2.get((size/2)-1).getSalary();
			double salary2 = list2.get((size)/2).getSalary();
			System.out.println((salary+salary2)/2);
		}
		else {
			System.out.println(list2.get((size/2)).getSalary());
		}
		
	}
}
