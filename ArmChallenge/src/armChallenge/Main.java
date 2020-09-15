package armChallenge;

import java.util.Arrays;
import java.util.Random;

public class Main {

	public static void main(String[] args) {
		initialiseConveyorBelt(5);

	}
	
	private static void initialiseConveyorBelt(int size) {
		Random r = new Random(); 
		char[] cb = new char[size]; 
		for(int l = 0; l < size; l++) {
			cb[l] = componentGenerator(r.nextInt(5));
			System.out.println(Arrays.toString(cb));
		}
		runFactory(cb); 
	}
	
	private static char componentGenerator(int ri) {
		switch(ri) {
		case 0:
		case 1: 
			return 'A';
		case 2:
			return 'B';
		case 3:
			return 'C';
		case 4:
			return ' ';
		default:
			System.out.println("WHAT!?!?");
			return 'X'; 
		}
			
		}
	
	private static void runFactory(char[] cb) {
		int count = 0;
		while(count < 100) {
			
		}
	}
}
	

