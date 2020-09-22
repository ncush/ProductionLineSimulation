package application;

import java.util.Random;
import java.util.Stack;

import components.A;
import components.B;
import components.C;
import components.Component;

public class ComponentFactory {
	private static int componentCount = 0; 
	private final Random r = new Random();
	private int percentA;
	private int percentB; 
	private int percentC;
	private int percentEmpty; 
	
	//Generates Components
	
	public ComponentFactory() { 
		percentA = 40; 
		percentB = 20;
		percentC = 20;
		percentEmpty = 20;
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
