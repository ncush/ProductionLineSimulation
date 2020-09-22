package components;
/**
 * 
 * @author NiallCushnahan
 *
 */
public class P implements Product {
	public static int numP = 0;  
	private String name; 
	private int id; 
	private A a; 
	private B b; 
	
	public P(A a, B b){
		id = ++numP; 
		name = "P";
		this.a = a; 
		this.b = b; 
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
