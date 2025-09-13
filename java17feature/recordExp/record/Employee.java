package java17feature.recordExp.record;

public record Employee(Integer id, String name, Integer salary) {
	
	public Employee{
		if(id < 1) {
			throw new IllegalArgumentException("Invalid Id");
		}
	}

}