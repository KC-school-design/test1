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
		
		
		g.fillOval(x, y, 20, 20);
		g.fillOval(x, y + 15, 20, 20);
		g.fillOval(x, y + 30, 20, 20);
		g.setColor(Color.black);
		g.fillOval(x + 4, y + 5, 4, 4);;
		g.fillOval(x + 12, y + 5, 4, 4);
		g.drawLine(x + 4, y + 13, x + 13, y + 13);
		
		// 3. Stick Arms (extending from the middle snowball at y + 23)
				g.setColor(new Color(101, 67, 33)); // Brown wood
				// Left arm + small twig finger
				g.drawLine(x + 2, y + 23, x - 10, y + 17);
				g.drawLine(x - 6, y + 19, x - 9, y + 14);
				// Right arm + small twig finger
				g.drawLine(x + 18, y + 23, x + 30, y + 17);
				g.drawLine(x + 26, y + 19, x + 29, y + 14);

				// 4. Scarf (wrapped at y + 16 between the head and middle snowball)
				g.setColor(Color.red);
				g.fillRect(x + 2, y + 16, 16, 4);	// Horizontal neck wrap
				g.fillRect(x + 12, y + 19, 4, 9);
		
		
		init(x,y);

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}


}