package armChallenge;

public class P implements Product {

	String name; 
	int id; 
	A a; 
	B b; 
	
	public P(int id){
		name = "P";
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}

}
