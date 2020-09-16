package armChallenge;

import java.util.Random;
import java.util.Stack;

public class Factory {
	//Runs the show
	
	public void start() {
		initialiseConveyorBelt();
	}
	
	private void initialiseConveyorBelt(int size) {
		Random r = new Random(); 
		Stack<Character> cb = new Stack<Character>(); 
		for(int l = 0; l < size; l++) {
			cb.add(componentGenerator(r.nextInt(5)));
			System.out.println(cb.toString());
		}
		runFactory(cb); 
	}
	
}
