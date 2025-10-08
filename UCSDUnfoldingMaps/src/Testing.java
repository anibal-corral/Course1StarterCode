import processing.core.PApplet;
import processing.core.PImage;

public class Testing extends PApplet {
	private String URL = "https://images.pexels.com/photos/733416/pexels-photo-733416.jpeg";
//private String URL = "http://cseweb.ucsd.edu/~minnes/palmTrees.jpg";
	private PImage backgroundImg;

	public void setup() {
		size(200, 200);
		backgroundImg = loadImage(URL, "jpg");
		backgroundImg.resize(0, height);
		image(backgroundImg, 0, 0);
	}

	public void draw() {
		int[] color = sunColorSet(second());
		fill(color[0], color[1], color[2]);
		// fill(0,0,0);
		ellipse(width / 4, height / 5, width / 5, height / 5);
	}

	public int[] sunColorSet(float seconds) {
		int[] rgb = new int[3];
		float diffFrom30 = Math.abs(30 - seconds);
		float ratio = diffFrom30 / 30;
		rgb[0] = (int) (255 * ratio);
		rgb[1] = (int) (255 * ratio);
		rgb[2] = 0;
		return rgb;
	}
}
/*
 * "#FFD100"; rgb(255,209,0);
 */
