package com.achyuta.stream84;
import java.util.List;
/*
 * Find the Average Salary of Employees Aged 30 or Younger:
  Calculate the average salary of employees aged 30 or younger.
 */

public class Q24FindAvgSalAgeBW30 {

	public static void main(String[] args) {
		System.err.println("********Calculate the average salary of employees aged 30 or younger.******");
		List<Employee> details = EmployeeAdder.addDetails();
	 double orElse = details
		.stream()
		.filter(emp->emp.getAge()<=30)
		.mapToDouble(Employee::getSalary)
		.average().orElse(0.0);
	 System.out.println("Average salary of age bw 30 -> "+orElse);
	}
}
