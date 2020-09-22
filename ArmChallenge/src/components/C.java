package components;
/**
 * 
 * @author NiallCushnahan
 * Defines the C component
 */
public class C implements Component {
	private String name; 
	private int id; 
	
	public C(int id){
		name = "C";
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
