package com.achyuta.stream84;

import java.util.stream.Collectors;

/*Find the Oldest Employee with the Lowest Salary:
//			   - Find the oldest employee with the lowest salary.
		*/
public class Q70FIndOldEmpWithLowSal {

	public static void main(String[] args) {
		System.err.println("*******Find the oldest employee with the lowest salary.*****");
	    EmployeeAdder.addDetails()
	    .stream()
	    .collect(Collectors.groupingBy(Employee::getAge,Collectors.minBy((k,v)->)))
	}
}
