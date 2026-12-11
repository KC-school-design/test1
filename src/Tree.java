import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;


public class Tree{
	private AffineTransform tx;
	private int x, y;						//position of the object
	private int vx, vy;						//movement variables
	private double scaleWidth = 1.0, scaleHeight = 1.0;
	// width so we can have different sizes
	private int width = 50;
	private Color color;

	public Tree(int x, int y) {
		this.x = x; 
		this.y = y;
		
		//randomize width for final version
		this.width = (int)(width);
		int green = (int)(Math.random() * (255 - 50 +1)) + 50;
		color = new Color(0, green, 0);


		//this.width = (int)(Math.random()*6)+5 ;
		
		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public Tree() {

		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y); 				//initialize the location of the image
									//use your variables
	}
	
	
	public void paint(Graphics g) {
		//these are the 2 lines of code needed draw an image on the screen
		Graphics2D g2 = (Graphics2D) g;
		int variable = 36;
		
		
		int[] xPoints = { x, x + width/2, x + width};
		int[] yPoints = { y, y-width, y };
		int[] yPointsMid = { y - 24, y-width - 24 , y - 24};
		int[] yPointsBottom = { y - 48, y-width - 48, y - 48};
		
		//int[] xPointsTrunk = { x , x+width , x, x };
		//int[] yPointsTrunk = { y , y-width , y, y };
		
		g.setColor(color);
		
		g.fillPolygon(xPoints, yPoints, xPoints.length);
		g.fillPolygon(xPoints, yPointsMid, xPoints.length);
		g.fillPolygon(xPoints, yPointsBottom, xPoints.length);
		
		
		//trunk
		g.setColor(new Color(101, 67, 33));
		
		g.fillRect(x + 12, y, width/2, width/3);
		
		//g.fillPolygon(xPoints, yPoints, xPoints.length);
		
		
		init(x,y);

	}
	
	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}


}