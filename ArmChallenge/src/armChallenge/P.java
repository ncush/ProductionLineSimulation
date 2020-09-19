package armChallenge;

public class P implements Product {

	private String name; 
	private int id; 
	private A a; 
	private B b; 
	
	public P(int id){
		name = "P";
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
