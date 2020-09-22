package application;

public class Main {

	public static void main(String[] args) {
		var pl = new ProductionLine(3); 
		pl.run(100);
		pl.generateStatistics();
	}
	
}

