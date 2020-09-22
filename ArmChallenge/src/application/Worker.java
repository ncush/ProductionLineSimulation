package application;

import components.Component;
import components.Product;

public class Worker {
	//Interacts with the belt and components to create new products
	static int numberWorkers; 
	private int id; 
	private Component leftHand;
	private Component rightHand; 
	private ProductFactory pf; 
	private int build; 
	
	public Worker() {
		id = ++numberWorkers;
		pf = new ProductFactory(); 
		leftHand = null; 
		rightHand = null; 
		build = 0; 
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Component getLeftHand() {
		return leftHand;
	}

	public void setLeftHand(Component leftHand) {
		this.leftHand = leftHand;
	}

	public Component getRightHand() {
		return rightHand;
	}

	public void setRightHand(Component rightHand) {
		this.rightHand = rightHand;
	}
	
	public int getBuild() {
		return build;
	}

	public void setBuild(int build) {
		this.build = build;
	}

	public Component work(Component c) {
		if (build > 0) {
			build();
			return c; 
		} else {
			if (c == null) {
				if(rightHand instanceof Product) {
					var p = rightHand; 
					rightHand = leftHand; 
					leftHand = null; 
					return p; 
				} else {
					return null; 
				}
			} else if (c instanceof Component && !(c instanceof Product))  {
				if(rightHand == null) {
					rightHand = c; 
					return null; 
				} else if (rightHand instanceof Component && !(rightHand instanceof Product)){
					try {
						rightHand = pf.generateProduct(rightHand, c);
						build();
						return null; 
					} catch (IllegalArgumentException e) {
						return c; 
					}
				} else if (rightHand instanceof Product && leftHand == null) {
					leftHand = c; 
					return null; 
				} else {
					return c; 
				}
			} else {
				return c; 
			}
		}
	}
	
	public void work() {
		build();
	}
	
	private void build() {
		if (build == 0){
			build = 3; 
		} else {
			if(build > 0) {
				--build; 
			}
		}	
	}
	
}
