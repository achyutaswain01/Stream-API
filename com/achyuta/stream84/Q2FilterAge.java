package com.achyuta.stream84;

import java.util.List;

public class Q2FilterAge {
	private static final String RED = "\033[1;31m"; // RED
	private static final String RESET = "\033[0m";
public static void main(String[] args) {
	System.out.println(RED+"*****Get a list of employees older than 30 years.********"+RESET);
	  List<Employee> listOfEmp= EmployeeAdder.addDetails();
	  listOfEmp
	  .stream()
	  .filter(age->age.getAge()>30)
	  .forEach(System.out::println);
}
}
