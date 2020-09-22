package components;
/**
 * 
 * @author NiallCushnahan
 * Defines the B component
 */
public class B implements Component{
	private String name; 
	private int id; 
	
	public B(int id){
		name = "B";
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
