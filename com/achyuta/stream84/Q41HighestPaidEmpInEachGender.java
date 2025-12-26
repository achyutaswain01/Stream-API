package com.achyuta.stream84;
import java.util.List;
import java.util.stream.Collectors;

/*
Find the Employee with the Highest Salary in Each Gender:
Find the employee with the highest salary for each gender (male and female).
 */
public class Q41HighestPaidEmpInEachGender {

	public static void main(String[] args) {
		System.err.println("******Find the employee with the highest salary for each gender (male and female).*****");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		//function function binary operator
		.collect(Collectors.toMap(Employee::getGender,k->k,(emp,emp1)->emp.getSalary()>=emp1.getSalary()?emp:emp1))
		.forEach((k,v)->System.out.println(k+" : "+v));
	}
}
