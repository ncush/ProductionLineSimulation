package application;
/**
 * 
 * @author NiallCushnahan
 * Used to interact with components on the conveyor belt. 
 */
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

	//Takes in a component from the conveyor belt, and returns a Component. 
	//Uses if statements to define rules
	public Component work(Component c) {
		//If the Worker is currently building a product, continue to build, and return the passed in component unchanged
		if (build > 0) {
			build();
			return c; 
		} else {
			if (c == null) {
				// If the passed in Component is null, and the Worker is holding a product
				// Return the product. Otherwise return null. 
				if(rightHand instanceof Product) {
					var p = rightHand; 
					rightHand = leftHand; 
					leftHand = null; 
					return p; 
				} else {
					return null; 
				}
			} else if (c instanceof Component && !(c instanceof Product))  {
				//If passed in value of Component
				//If the right hand is null, hold the component. 
				if(rightHand == null) {
					rightHand = c; 
					return null; 
					
				//If the right hand has a component
				//Try to make a product
				} else if (rightHand instanceof Component && !(rightHand instanceof Product)){
					try {
						rightHand = pf.generateProduct(rightHand, c);
						build();
						return null; 
				//If making a product fails
				//return the component
					} catch (IllegalArgumentException e) {
						return c; 
					}
				//If Holding a product already
				//If left hand empty, hold component
				//otherwise return component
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
	
	//If no component is passed in, attempt to build. 
	public void work() {
		build();
	}
	
	//Build defines a count down for how long it takes to build a product. 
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
