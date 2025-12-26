package com.achyuta.stream84;

import java.util.List;

/*Find the Names of Male Employees with Salaries Over $60,000:
- Retrieve the names of male employees with salaries over
 * 
 */
public class Q25NameOfMaleEmpSalOver60000 {

	public static void main(String[] args) {
		System.err.println("******* Retrieve the names of male employees with salaries over $53,000.***********");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getGender().equalsIgnoreCase("male") && emp.getSalary()>53000)
		.forEach(System.out::println);
	}
}
