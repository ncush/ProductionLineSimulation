package armChallenge;

public class ProductionLine {
	int length; 
	Worker[][] workers; 
	ConveyorBelt belt;
	
	public ProductionLine(int length) { 
		this.length = length; 
		belt = new ConveyorBelt(length);
		workers = generateWorkers(length, belt.numWorkers);
		
	}
	
	private Worker[][] generateWorkers(int length, int numWorkers) {
		Worker[][] workers = new Worker[numWorkers][length];
		for(int l = 0; l < numWorkers; l++) {
			for(int i = 0; i < length; i++) {
				workers[l][i] = new Worker();
			}
		}
		return workers; 
	}
}
