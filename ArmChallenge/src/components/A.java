package components;
/**
 * 
 * @author NiallCushnahan
 * Defines the A Component
 */
public class A implements Component{
	
	private String name; 
	private int id; 
	
	public A(int id){
		name = "A";
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}
	
	@Override
	public String toString() {
		return name;
	}

}
