package application;

import Components.Component;
import Components.Product;

public class ProductionLine {
	private Product[] productsMade; 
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
			System.out.println("----Begin Step " + l + " ----");
			System.out.println(belt.getBelt());
			//Workers interact with Conveyor Belt
			for(int i = 0; i< length; i++) {
				boolean change = false; 
				for(int j = 0; j < workers.length; j++) {
					System.out.println("---- Worker " + i + " " + j + " ----");
					System.out.println("LH: "+ workers[j][i].getLeftHand() + " RH: " + workers[j][i].getRightHand() + " build: " + workers[j][i].getBuild() );
					System.out.println(belt.getBelt());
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
					System.out.println("LH: "+ workers[j][i].getLeftHand() + " RH: " + workers[j][i].getRightHand() + " build: " + workers[j][i].getBuild() );
					System.out.println(belt.getBelt());
					System.out.println("---- End Worker ----");
				}
				
			}
			//Move Belt one step
			belt.move();
		}
		
	}
}
