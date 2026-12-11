import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;


public class Snowflake{
	private AffineTransform tx;
	private int x, y;						//position of the object
	private int vx = 1 , vy = 1;						//movement variables
	private double scaleWidth = 1.0, scaleHeight = 1.0;
	private int width = 10;
	private int changeDir = 0;  
	
	public Snowflake(int x, int y) {
		this.x = x;  
		this.y = -y; // will fall starting from above the frame 
		
		//randomize width
		this.width = (int)(Math.random() *(6)) +5;
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public Snowflake() {

		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	private int randomHorizontalSpeed() {
		// Picks a value from -2 to 2
		return (int) (Math.random() * 5) - 2;
	}
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		
		this.changeDir = (int) (Math.random() * 80) - 10;
		 y += vy;
		 x += vx;
		
		 changeDir--;
			if (changeDir <= 0) {
				vx = randomHorizontalSpeed();
				changeDir = (int) (Math.random() * 30) + 15; 
			}
		 
		/* 
		 x += Math.random() * (5) ;
		 
		 if (x % 4 == 0) {
			 x += Math.random() * (-5);
		 }
		*/

		 //snow wraps around 
		 if(y > 600) {
			 y = -width - 10;
		 }
		
		 // snow wraps around the x borders
		 if (x > 900) {
			 x = width;
		 }
		 else if (x < 0){
			 x = 900;
		 }
		 
		
		 
		 
		
		//change the color so it shows p
		g.setColor(Color.white);
		g.fillOval(x, y, width, width);
		g.fillOval(x, width, vy, vx);
		
		init(x,y);

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}


}