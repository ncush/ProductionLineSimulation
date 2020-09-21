package armChallenge;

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
			//Workers interact with Conveyor Belt
			for(int i = 0; i< workers.length; i++) {
				workers[l][i].work(id);
			}
			//Move Belt one step
			belt.move();
		}
		
	}
}
