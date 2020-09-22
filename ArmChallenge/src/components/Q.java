package components;
/**
 * 
 * @author NiallCushnahan
 * Defines the Q Product 
 * Made up of an A component and a C component 
 */
public class Q implements Product {
	public static int numQ = 0; 
	private String name; 
	private int id; 
	private A a; 
	private C c; 
	
	public Q(A a, C c){
		id = ++numQ; 
		name = "Q";
		this.a = a; 
		this.c = c; 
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
