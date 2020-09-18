package armChallenge;

import java.util.Stack;

public class ConveyorBelt {
	ComponentFactory cf; 
	Stack<Component> belt; 
	final int numWorkers = 2; 
	//Holds components and moves them down a belt
	
	public ConveyorBelt(int length) {
		this.length = length; 
		this.belt = new Stack<Component>(); 
	}
	
	private Stack<Component> initialiseBelt() {
		
	}
	
	
}
