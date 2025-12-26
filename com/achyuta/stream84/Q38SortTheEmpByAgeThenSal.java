package com.achyuta.stream84;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/*
 * Sort Employees by Age, Then by Salary:
Sort employees first by age in ascending order, and then by salary in descending order.
 */
public class Q38SortTheEmpByAgeThenSal {

	public static void main(String[] args) {
		System.err.println("**********Sort employees first by age in ascending order, and then by salary in descending order*******");
		List<Employee> list = EmployeeAdder.addDetails();
		Stream<Employee> sorted = list
		.stream()
		.sorted(Comparator.comparing(Employee::getAge).thenComparing((emp1,emp2)->Double.compare(emp2.getSalary(), emp1.getSalary())));
		sorted.forEach(System.out::println);
	}
}
