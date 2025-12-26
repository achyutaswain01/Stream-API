package com.achyuta.stream84;
import java.util.List;

/*Find the Two Highest Paid Female Employees:
//			   - Find and display the names of the two highest-paid female employees.
		System.out.println(RED+"**********Find and display the names of the two highest-paid female employees.*****"+RESET);

 * 
 */
public class Q40FindTwoHighetPainFemaleEmp {

	public static void main(String[] args) {
		System.err.println("**********Find and display the names of the two highest-paid female employees.*****");
		List<Employee> list = EmployeeAdder.addDetails();
		list
		.stream()
		.filter(emp->emp.getGender().equalsIgnoreCase("female"))
		.sorted((e1,e2)->Double.compare(e2.getSalary(), e1.getSalary()))
		.limit(2)
		.forEach(emp->System.out.println("Name : "+emp.getName()+" : Employee Sal"+emp.getSalary()+" : Gender: "+emp.getGender()));
	}
}
