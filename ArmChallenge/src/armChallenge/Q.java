package armChallenge;

public class Q implements Product {
	private String name; 
	private int id; 
	private A a; 
	private C c; 
	
	public Q(int id, A a, C c){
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
