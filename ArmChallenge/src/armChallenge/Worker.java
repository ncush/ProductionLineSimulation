package armChallenge;

public class Worker {
	//Interacts with the belt and components to create new products
	private int id; 
	private Component leftHand;
	private Component rightHand; 
	
	public Worker(int id) {
		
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
	
	public void work(Component c) {
		//8 possible scenarios
		
		
		if(rightHand == null && leftHand == null) {
			rightHand = c; 
		} else {
			if (rightHand)
		}
		
	}
	
}
