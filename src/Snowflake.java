import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;


public class Snowflake{
	private AffineTransform tx;
	private int x, y;						//position of the object
	private int vx, vy = 5;						//movement variables
	private double scaleWidth = 1.0, scaleHeight = 1.0;
	private int width = 10;
	
	public Snowflake(int x, int y) {
		this.x = x;  
		this.y = -y; // will fall starting from above the frame 
		
		//randomize width
		this.width = (int)(Math.random() *(15-5+1)) +5;
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public Snowflake() {

		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		 y += vy;
		 
		 
		 //snow wraps around 
		 if(y > 600) {
			 y = -width;
		 }
		
		
		//change the color so it shows p
		g.setColor(Color.white);
		g.fillOval(x, y, width, width);
		
		init(x,y);

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}


}
