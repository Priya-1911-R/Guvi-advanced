package java17feature.recordExp;

 import java17feature.recordExp.record.CustomImmutableClass;
 import java17feature.recordExp.record.Employee;

 public class Implementation {
 	
 	public static void main(String args[]) {
 		
 		final String name = "Raj";
 		
 		Employee emp = new Employee(1, "Priya", 30000);
 		
 		System.out.println("Id = "+emp.id());
 		System.out.println("name = "+emp.name());
 		System.out.println("salary = "+emp.salary());
 		
 		
 		CustomImmutableClass imm = new CustomImmutableClass("Priya", 12);
 		
 		
 		String s = "Java";
 		s = s.concat(" Programming ");
 		System.out.println("s = "+s);
 		
 	}

 }
 
