package application;

import components.A;
import components.B;
import components.C;
import components.Component;
import components.P;
import components.Q;

/**
 * 
 * @author NiallCushnahan
 * This class is for counting components. 
 */

public class ComponentCounter {
	private int a;
	private int b;
	private int c; 
	private int p; 
	private int q; 
	private int totalComponent;
	private int totalProduct;
	
	public ComponentCounter() {
		a = 0; 
		b = 0;
		c = 0; 
		p = 0; 
		q = 0; 
		totalComponent = 0; 
		totalProduct = 0; 
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	public int getC() {
		return c;
	}



	public void setC(int c) {
		this.c = c;
	}

	public int getP() {
		return p;
	}

	public void setP(int p) {
		this.p = p;
	}

	public int getQ() {
		return q;
	}

	public void setQ(int q) {
		this.q = q;
	}

	public int getTotalComponent() {
		return totalComponent;
	}

	public void setTotalComponent(int totalComponent) {
		this.totalComponent = totalComponent;
	}

	public int getTotalProduct() {
		return totalProduct;
	}

	public void setTotalProduct(int totalProduct) {
		this.totalProduct = totalProduct;
	}
	
	//Takes in a component
	//Finds the specific Component
	//adds to the counter for that Component
	public void count(Component co) {
		if (co instanceof A) {
			++a;
			++totalComponent;
		} else if (co instanceof B) {
			++b;
			++totalComponent;
		} else if (co instanceof C) {
			++c;
			++totalComponent;
		} else if (co instanceof P) {
			++p; 
			++totalProduct; 
		} else if (co instanceof Q) {
			++q; 
			++totalProduct;
		} else if (co == null){
			
		} else {
			System.out.println("Unexpected Input");
		}
	}
}
