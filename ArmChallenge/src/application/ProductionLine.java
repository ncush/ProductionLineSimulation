package application;

import components.Component;
/**
 * 
 * @author NiallCushnahan
 * This class has an array of Worker arrays, and a ConveyorBelt
 * 
 */

public class ProductionLine {
	private int length; 
	private Worker[][] workers; 
	private ConveyorBelt belt;
	
	//Length defines the length of the worker arrays, and the ConveyorBelt
	//The number of worker arrays is taken from the numWorkers property of the conveyorBelt.
	public ProductionLine(int length) { 
		this.length = length; 
		belt = new ConveyorBelt(length);
		workers = generateWorkers(length, belt.getNumWorkers());
		
	}
	
	//Generates the worker arrays
	//length - How many workers in the arrays
	//numWorkers - How many Worker arrays
	private Worker[][] generateWorkers(int length, int numWorkers) {
		Worker[][] workers = new Worker[numWorkers][length];
		for(int l = 0; l < length; l++) {
			for(int i = 0; i < numWorkers; i++) {
				workers[i][l] = new Worker();
			}
		}
		return workers; 
	}
	
	//This method runs the production line 
	//The workers interact with the components on the conveyor belt. 
	//Takes an argument of steps, which defines how many times this method will be run. 
	public void run(int steps) {
		for (int l = 0; l<steps; l++) {
			System.out.println("---- Begin Step " + l + " ----");
			System.out.println("Before Worker Interaction: " + belt.getBelt());
			for(int i = 0; i< length; i++) {
				//change is used to check if any worker on this part of belt has interacted with it.
				//If they have, change will be true, and any other worker on this section of the belt
				//will not be allowed to interact with the belt. 
				boolean change = false; 
				for(int j = 0; j < workers.length; j++) {
					if(change == false) {
						Component temp; 
						// passes component into worker, and gets a component back
						temp = workers[j][i].work(belt.getBelt().get(i));
						//if the component is different from the one passed into Worker, change will be set to true
						change = temp == belt.getBelt().get(i) ? false : true; 
						//The component at the current section of the belt is set to the component passed back from the Worker
						belt.getBelt().set(i, temp);
					} else {
						if(workers[j][i].getBuild() > 0) {
							//Allows worker to continue building product
							workers[j][i].work();
						}
					}
				}
				
			}
			
			System.out.println("After Worker Interaction" + belt.getBelt());
			System.out.println("---- End Step " + l + " ----");
			//Move Belt one step
			belt.move();
		}
		System.out.println("Run Finished");
	}
	
	//Generates statistics and prints them. 
	public void generateStatistics() {
		ComponentCounter cc = belt.getCc(); 
		System.out.printf("Number of Finished Products: \n"
				+ "Total: " + cc.getTotalProduct() + "\n"
					+ "P: " + cc.getP() + "\n"
					+ "Q: " + cc.getQ() + "\n"
				+ "Number of Missed Components \n"
				+ "Total: " + cc.getTotalComponent() + "\n"
					+ "A: " + cc.getA() + "\n"
					+ "B: " + cc.getB() + "\n"
					+ "C: " + cc.getC() + "\n");
	}
}
