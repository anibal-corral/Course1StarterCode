package guimodule;

import processing.core.PApplet;

public class MyDisplay extends PApplet {
	private int counter;

	public void setup() {
		size(400,400);
		background(0,0,0);
	}
	public void draw() {
		counter++;
		fill(255,255,0);
		ellipse(200,200,390,390);
		fill(0,0,0);
		ellipse(120,130,50,70);
		fill(0,255,0);
		ellipse(280,130,50,70);
		//fill(255,0,0);
		noFill();
		arc(200, 280, 75, 75, 0, PI);
	}
	
}
