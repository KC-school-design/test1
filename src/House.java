import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

public class House {
	private AffineTransform tx;
	private int x, y;						// position of the object
	private int vx, vy;						// movement variables
	private double scaleWidth = 1.0, scaleHeight = 1.0;
	private int width = 80;					// small width so it fits easily in 900x600
	private Color wallColor;
	private Color roofColor;

	public House(int x, int y) {
		this.x = x;
		this.y = y;

		// Warm beige/tan wall color
		int red = (int)(Math.random() * 40) + 200;
		int green = (int)(Math.random() * 40) + 180;
		int blue = (int)(Math.random() * 40) + 140;
		wallColor = new Color(red, green, blue);
		
		roofColor = new Color(139, 69, 19); // Saddle brown

		tx = AffineTransform.getTranslateInstance(0, 0);
		init(x, y);
	}

	public House() {
		this(410, 350); // Default centered position inside 900x600
	}

	public void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;

		int height = (int)(width * 0.8);	// 64 px tall
		int roofHeight = width / 2;			// 40 px tall

		// 1. Main House Body (4-corner polygon)
		int[] xPointsWall = { x, x + width, x + width, x };
		int[] yPointsWall = { y, y, y + height, y + height };

		g.setColor(wallColor);
		g.fillPolygon(xPointsWall, yPointsWall, xPointsWall.length);

		// 2. Roof (3-corner triangle polygon)
		int overhang = width / 10;
		int[] xPointsRoof = { x - overhang, x + width / 2, x + width + overhang };
		int[] yPointsRoof = { y, y - roofHeight, y };

		g.setColor(roofColor);
		g.fillPolygon(xPointsRoof, yPointsRoof, xPointsRoof.length);

		// 3. Door (4-corner polygon)
		int doorW = width / 4;
		int doorH = height / 2;
		int doorX = x + (width - doorW) / 2;
		int doorY = y + height - doorH;

		int[] xPointsDoor = { doorX, doorX + doorW, doorX + doorW, doorX };
		int[] yPointsDoor = { doorY, doorY, y + height, y + height };

		g.setColor(new Color(90, 50, 20));
		g.fillPolygon(xPointsDoor, yPointsDoor, xPointsDoor.length);

		// 4. Window (4-corner polygon)
		int winSize = width / 5;
		int winX = x + width / 6;
		int winY = y + height / 4;

		int[] xPointsWin = { winX, winX + winSize, winX + winSize, winX };
		int[] yPointsWin = { winY, winY, winY + winSize, winY + winSize };

		g.setColor(new Color(173, 216, 230));
		g.fillPolygon(xPointsWin, yPointsWin, xPointsWin.length);

		init(x, y);
	}

	private void init(double a, double b) {
		tx.setToTranslation(a, b);
		tx.scale(scaleWidth, scaleHeight);
	}
}