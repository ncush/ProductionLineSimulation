package application;
/**
 * 
 * @author NiallCushnahan
 *
 */
public class Main {

	public static void main(String[] args) {
		if (args.length < 1) {
			run();
		} else {
			run(args);
		}
	}
	public static void run() {
		//Create a Production Line of length 3
		var pl = new ProductionLine(3); 
		//Run Production Line for 100 steps
		pl.run(100);
		//Print Statistics for the 100 step run
		pl.generateStatistics();
	}
	
	//Run with args
	public static void run(String[] args) {
		try {
			int length = Integer.parseInt(args[0]);
			int steps = Integer.parseInt(args[1]);
			var pl = new ProductionLine(length); 
			pl.run(steps);
			pl.generateStatistics();
		} catch(NumberFormatException e) {
			System.out.println("Issues with input argument. Please enter two integer values.");
		}
		
		
	
	}
		
	
}

