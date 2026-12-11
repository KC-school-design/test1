import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;


public class Snowman{
	private AffineTransform tx;
	private int x, y;						//position of the object
	private int vx, vy;						//movement variables
	private double scaleWidth = 1.0, scaleHeight = 1.0;
	// width so we can have different sizes
	private int width = 20;

	
	
	public Snowman(int x, int y) {
		this.x = x; 
		this.y = y;
		
		//randomize width for final version
		this.width = (int)(width);
		

		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public Snowman() {

		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;		
		g.setColor(Color.white);
		
		
		g.fillOval(x, y, 30, 30);
		g.fillOval(x, y - 30, 30, 30);
		g.fillOval(x, y - 60, 30, 30);
		
		
		
		init(x,y);

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}


}