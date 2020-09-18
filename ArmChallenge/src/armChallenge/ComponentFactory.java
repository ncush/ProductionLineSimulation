package armChallenge;

import java.util.Random;
import java.util.Stack;

public class ComponentFactory {
	static int componentCount = 0; 
	final Random r = new Random();
	int percentA;
	int percentB; 
	int percentC;
	int percentEmpty; 
	
	//Generates Components
	
	public ComponentFactory() { 
		percentA = 40; 
		percentB = 20;
		percentC = 20;
		percentEmpty = 20;
	}
	
	
	public Component generateComponent() {
		int ri = r.nextInt(100); 
		int sum = percentA; 
		if(ri < sum) {
			return new A(++componentCount); 
		} else if(ri < sum += percentB) {
			
		}
	}
	
}
