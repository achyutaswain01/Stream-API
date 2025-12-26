package com.achyuta.stream84;
import java.util.List;
import java.util.stream.Collectors;
public class Q14GroupByAge {

	public static void main(String[] args) {
		List<Employee> details = EmployeeAdder.addDetails();
		System.out.println("******* Group employees into age groups (e.g., 20-30, 31-40, etc.") ;
		 details
		.stream()
		.collect(Collectors.groupingBy(emp->{
			int age =emp.getAge();
			if(age>20 && age<30) {
				return "20-30";
			}
			else if(age>30 && age<40) {
				return "30-40";
				
			}
			else 
				return "40+";
	    
		}))
		.forEach((k,v)->System.out.println(k+" : "+v));
		 
		
	
	}
}
