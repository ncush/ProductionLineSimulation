package application;

import java.util.ArrayList;

import components.Component;

public class ConveyorBelt {
	private ComponentCounter cc; 
	private ComponentFactory cf; 
	private ArrayList<Component> belt; 
	private final int numWorkers = 2;
	private int length; 
	//Holds components and moves them down a belt
	
	public ConveyorBelt(int length ) {
		cf = new ComponentFactory();
		cc = new ComponentCounter();
		this.length = length; 
		this.belt = new ArrayList<Component>();
		initialiseBelt();

	}
	
	public ComponentFactory getCf() {
		return cf;
	}

	public void setCf(ComponentFactory cf) {
		this.cf = cf;
	}

	public ArrayList<Component> getBelt() {
		return belt;
	}

	public void setBelt(ArrayList<Component> belt) {
		this.belt = belt;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getNumWorkers() {
		return numWorkers;
	}

	public ComponentCounter getCc() {
		return cc;
	}

	public void setCc(ComponentCounter cc) {
		this.cc = cc;
	}

	private void initialiseBelt() {
		for(int l = 0; l<length; l++) {
			belt.add(cf.generateComponent()); 
			System.out.println(belt);
		}
		
	}
	
	public void move() {
		cc.count(belt.remove(length-1));
		belt.add(0,cf.generateComponent());
		
	}
	
	
}
