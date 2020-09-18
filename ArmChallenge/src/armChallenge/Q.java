package armChallenge;

public class Q implements Product {
	String name; 
	int id; 
	A a; 
	C c; 
	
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
}
