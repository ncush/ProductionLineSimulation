package application;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Random;
import java.util.Stack;

import Components.A;
import Components.B;
import Components.Component;

public class Main {

	public static void main(String[] args) {
		var pl = new ProductionLine(3); 
		pl.run(100);
		
		Component leftHand = new A(10);
		Component rightHand = new B(10);
		Component[] hands = {leftHand, rightHand}; 
		ProductFactory pf  = new ProductFactory();
		
		
		pf.generateProduct(leftHand, rightHand);
		
		
	}
	
	private static void initialiseConveyorBelt(int size) {
		Random r = new Random(); 
		Stack<Character> cb = new Stack<Character>(); 
		for(int l = 0; l < size; l++) {
			cb.add(componentGenerator(r.nextInt(5)));
			System.out.println(cb.toString());
		}
		//runFactory(cb); 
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
	/*
	private static void runFactory(Stack cb) {
		int count = 0;
		while(count < 100) {
			cb = workersWorking(cb);
			cb.add(0, cb.peek());
			cb.pop();
			System.out.println(cb.toString());
			count++;
		}
	}*/
	/*
	private static Stack<Character> workersWorking(Stack cb) {
		for(int l=0; l<cb.size(); l++) {
			
		}
	} */
}
	

