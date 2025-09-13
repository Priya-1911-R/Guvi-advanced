package java17feature.recordExp.record;

public final class CustomImmutableClass {
	
	private final String name;
	private final Integer id;

	
	public CustomImmutableClass(String name, Integer id) {
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public Integer getId() {
		return id;
	}
	
}