package armChallenge;

import java.util.Stack;

public class ConveyorBelt {
	private ComponentFactory cf; 
	private Stack<Component> belt; 
	private final int numWorkers = 2;
	private int length; 
	//Holds components and moves them down a belt
	
	public ConveyorBelt(int length ) {
		cf = new ComponentFactory();
		this.length = length; 
		this.belt = new Stack<Component>();
		initialiseBelt();
	}
	
	public ComponentFactory getCf() {
		return cf;
	}

	public void setCf(ComponentFactory cf) {
		this.cf = cf;
	}

	public Stack<Component> getBelt() {
		return belt;
	}

	public void setBelt(Stack<Component> belt) {
		this.belt = belt;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getNumWorkers() {
		return numWorkers;
	}



	private void initialiseBelt() {
		for(int l = 0; l<length; l++) {
			belt.add(cf.generateComponent()); 
			System.out.println(belt);
		}
		
	}
	
	
}
