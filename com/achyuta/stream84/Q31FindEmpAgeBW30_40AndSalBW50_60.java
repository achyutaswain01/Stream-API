package com.achyuta.stream84;

import java.util.List;

/*
 * Find the Names of Employees Aged 30-40 with Salaries Between $50,000 and $60,000:
Retrieve the names of employees aged 30-40 with salaries between $50,000 and $60,000.
 */
public class Q31FindEmpAgeBW30_40AndSalBW50_60 {

	public static void main(String[] args) {
		System.err.println("******Retrieve the names of employees aged 30-40 with salaries between $50,000 and $60,000.*******");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->(emp.getAge()>30 && emp.getAge()<=40) &&(emp.getSalary()>50000 && emp.getSalary()<=60000))
		.forEach(System.out::println);
	}
}
