package application;

import java.util.Random;
import java.util.Stack;

import components.A;
import components.B;
import components.C;
import components.Component;
/**
 * 
 * @author NiallCushnahan
 * This class is used to generate components.
 * 
 */
public class ComponentFactory {
	private static int componentCount = 0; 
	private final Random r = new Random();
	private int percentA;
	private int percentB; 
	private int percentC;
	private int percentEmpty; 
	
	public ComponentFactory() {
		this(40, 20, 20, 20);
	}
	
	public ComponentFactory(int percentA, int percentB, int percentC) {
		this(percentA, percentB, percentC, (100 - (percentA + percentB + percentC)));
	}
	
	//Percent ints define the frequency with which each component is generated. 
	public ComponentFactory(int percentA, int percentB, int percentC, int percentEmpty) { 
		this.percentA = percentA;
		this.percentB = percentB;
		this.percentC = percentC;
		this.percentEmpty = percentEmpty;
	}
	
	
	public int getPercentA() {
		return percentA;
	}


	public void setPercentA(int percentA) {
		this.percentA = percentA;
	}

	public int getPercentB() {
		return percentB;
	}

	public void setPercentB(int percentB) {
		this.percentB = percentB;
	}

	public int getPercentC() {
		return percentC;
	}

	public void setPercentC(int percentC) {
		this.percentC = percentC;
	}

	public int getPercentEmpty() {
		return percentEmpty;
	}

	public void setPercentEmpty(int percentEmpty) {
		this.percentEmpty = percentEmpty;
	}
	
	//Generates a random number, and uses it to select a component. 
	//The chosen component is returned. 
	public Component generateComponent() {
		int ri = r.nextInt(100); 
		int sum = percentA; 
		if(ri < sum) {
			return new A(++componentCount); 
		} else if(ri < (sum += percentB)) {
			return new B(++componentCount);
		} else if(ri < (sum += percentC)) {
			return new C(++componentCount); 
		} else if (ri < (sum += percentEmpty)) {
			return null;
		} else {
			System.out.println("ERROR: Over Limit Component Factory");
			return null;
		}
	}
	
	
	
}
