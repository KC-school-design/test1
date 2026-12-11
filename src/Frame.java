import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Frame extends JPanel implements ActionListener, MouseListener, KeyListener {

	//frame width/height
	private int width = 900;
	private int height = 600;

	//font
	private Font biggerFont = new Font("sans serif", Font.PLAIN, 38);
	
	//snow
	private Snowflake[] snow = new Snowflake[100];
	
	//trees
	private Tree[] trees = new Tree[20];
	
	private Snowman[] Snowpeople = new Snowman[8];
	
	private House[] house = new House[5];
	
	public void paint(Graphics g) {
		super.paintComponent(g);
		
		//draw background color
		g.setColor(Color.orange);
		g.fillRect(0, 0, width, height);
		g.setColor(Color.gray);
		g.fillRect(0, 300, width, 300);
		
		// draw the object
		for(Snowflake flake: snow) {// for each Snowflake in snow
			flake.paint(g);
		}
		
		//call the paint method of each Tree object
		//now that they exist
		for(Tree tree : trees) { // for each tree in Trees
			tree.paint(g);
		}
		
		for(Snowman Snowman : Snowpeople) {
			Snowman.paint(g);
		}
		
		for(House House : house) {
			House.paint(g);
		}
		
		//set font for text if needed
		g.setFont(biggerFont);

		
	}
	
	/*
	 * Setup any object or arrays of objects
	 */
	public void setup() {
		// actually create the snowflakes
		for(int i = 0; i < snow.length; i++) {
			
			int x = (int)(Math.random() * width);
			
			int y = (int)(Math.random() * height);
			snow[i] = new Snowflake(x,y);
		}
		
		// create the Tree objects for the Tree array
		for(int i = 0; i < trees.length; i++) {
			int x = (int)(Math.random() * width);
			
			// determine where your "ground is and update this
			int y = (int)(Math.random() * height) + 300;
			trees[i] = new Tree(x, y);
		}
		
		for(int i = 0; i < Snowpeople.length; i++) {
			int x = (int)(Math.random() * width);
			
			int y = (int)(Math.random() * height) + 300;
			Snowpeople[i] = new Snowman(x, y);
		}
			
		for(int i = 0; i < house.length; i++) {
			int x = (int)(Math.random() * width);
			
			int y = (int)(Math.random() * height) + 300;
			house[i] = new House(x, y);
		}
		
		
	}
	
	
	public static void main(String[] arg) {
		
		Frame f = new Frame();
	}
	
	public Frame() {
		JFrame f = new JFrame("Winter Wonderland");
		f.setSize(new Dimension(width, height));
		f.setBackground(Color.blue);
		f.add(this);
		f.setResizable(false);
 		f.addMouseListener(this);
		f.addKeyListener(this);
		
		//call setup method
		setup();
		
		
		Timer t = new Timer(16, this);
		t.start();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setVisible(true);
	}
	
	
	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent m) {
	
	}

	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		repaint();
	}

	@Override
	public void keyPressed(KeyEvent arg0) {
		// TODO Auto-generated method stub
		System.out.println(arg0.getKeyCode());
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

}