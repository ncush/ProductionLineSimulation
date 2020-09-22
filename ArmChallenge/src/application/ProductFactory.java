package application;

import components.A;
import components.B;
import components.C;
import components.Component;
import components.P;
import components.Product;
import components.Q;

public class ProductFactory {
	
	public Product generateProduct(Component comp1, Component comp2) throws IllegalArgumentException{	
		if(comp1 instanceof A && comp2 instanceof B) {
			return new P((A)comp1, (B)comp2);
		} else if (comp1 instanceof B && comp2 instanceof A) {
			return new P((A)comp2, (B)comp1);
		} else if(comp1 instanceof A && comp2 instanceof C) {
			return new Q((A)comp1, (C)comp2);
		} else if (comp1 instanceof C && comp2 instanceof A) {
			return new Q((A)comp2, (C)comp1);
		} else {
			throw new IllegalArgumentException(); 
		}
	}

}
