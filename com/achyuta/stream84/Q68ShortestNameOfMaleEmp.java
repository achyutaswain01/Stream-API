package com.achyuta.stream84;


/*ind the Employee with the Shortest Name Among Male Employees:
//			   - Find the male employee with the shortest name.
		System.out.println(RED+"********Find the male employee with the shortest name.*****"+RESET);

 * 
 */
public class Q68ShortestNameOfMaleEmp {

	public static void main(String[] args) {
		System.err.println("********Find the male employee with the shortest name.*****");
		EmployeeAdder.addDetails()
		.stream()
		.filter(k->k.getGender().equals("Male"))
		.min((k,v)->Integer.compare(k.getName().length(), v.getName().length())).ifPresent(System.out::println);
	}
}
