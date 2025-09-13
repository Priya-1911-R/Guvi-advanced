package test;


	import java.util.*;
	import java.util.stream.Collectors;

	class Employee {
	    private int id;
	    private String name;
	    private int age;

	    public Employee(int id, String name, int age) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public int getAge() { return age; }

	    @Override
	    public String toString() {
	        return id + " - " + name + " (" + age + ")";
	    }
	}

public class EmployeeSortByAge {
	    public static void main(String[] args) {
	        List<Employee> employees = Arrays.asList(
	                new Employee(101, "Priya", 21),
	                new Employee(102, "Venkat", 25),
	                new Employee(103, "Sunty", 23),
	                new Employee(104, "Magilini", 24)
	        );

	        // Sort by age and collect into LinkedHashMap to maintain order
	        Map<Integer, String> sortedByAge = employees.stream()
	                .sorted(Comparator.comparingInt(Employee::getAge))
	                .collect(Collectors.toMap(
	                        Employee::getId,
	                        Employee::getName,
	                        (e1, e2) -> e1,
	                        LinkedHashMap::new
	                ));

	        System.out.println("Sorted by Age: " + sortedByAge);
	    }
	}



