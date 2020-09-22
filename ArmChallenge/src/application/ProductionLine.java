package application;

import components.Component;

public class ProductionLine {
	private int length; 
	private Worker[][] workers; 
	private ConveyorBelt belt;
	
	public ProductionLine(int length) { 
		this.length = length; 
		belt = new ConveyorBelt(length);
		workers = generateWorkers(length, belt.getNumWorkers());
		
	}
	
	private Worker[][] generateWorkers(int length, int numWorkers) {
		Worker[][] workers = new Worker[numWorkers][length];
		for(int l = 0; l < length; l++) {
			for(int i = 0; i < numWorkers; i++) {
				workers[i][l] = new Worker();
			}
		}
		return workers; 
	}
	
	public void run(int steps) {
		for (int l = 0; l<steps; l++) {
			System.out.println("---- Begin Step " + l + " ----");
			System.out.println("Before Worker Interaction: " + belt.getBelt());
			//Workers interact with Conveyor Belt
			for(int i = 0; i< length; i++) {
				boolean change = false; 
				for(int j = 0; j < workers.length; j++) {
					if(change == false) {
						Component temp; 
						temp = workers[j][i].work(belt.getBelt().get(i));
						change = temp == belt.getBelt().get(i) ? false : true; 
						belt.getBelt().set(i, temp);
					} else {
						if(workers[j][i].getBuild() > 0) {
							workers[j][i].work();
						}
					}
				}
				
			}
			//Move Belt one step
			System.out.println("After Worker Interaction" + belt.getBelt());
			System.out.println("---- End Step " + l + " ----");
			belt.move();
		}
	}
	
	
	public void generateStatistics() {
		System.out.printf("Number of Finished Products: \n"
				+ "Total: " + belt.getCc().getTotalProduct() + "\n");
	}
}
