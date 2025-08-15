import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import hsa2.GraphicsConsole;
import tools.Shape;
import tools.ShapeTool;

public class CustomGraphicMaker {
	public static void main(String[] args) {
		new CustomGraphicMaker();
		System.exit(0);
	}

	// global variables
	// screen size
	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	int SCRWIDTH = (int) screenSize.getWidth() / 2;
	int SCRHEIGHT = 750;

	// settup graphics console and console ui
	GraphicsConsole gc = new GraphicsConsole(SCRWIDTH, SCRHEIGHT, "Drawings");
	int sleepTime = 5;
	ConsoleUI console = new ConsoleUI();
	boolean mouseUp = true;
	boolean keyUp = true;
	boolean mouseMotion = false;

	// image
	String filePath = "images/tokyo_night.jpg";
	BufferedImage myPicture;
	int imageX;
	int imageY;

	// default shapes
	Shape[] defaultShapes = new Shape[] {
		new Shape(new Rectangle(0, 0, 100, 100), Color.BLACK, 1),
		new Shape(new Rectangle(0, 0, 100, 100), Color.BLACK, 2),
		new Shape(new Polygon(new int[] {50, 50}, new int[] {0, 100}, 2), 20, Color.BLACK),
		new Shape(new Polygon(new int[] {0, 100, 50, 50}, new int[] {0, 50, 100, 50}, 4), Color.BLACK)
	};

	/**
	 * setups the graphics program
	 */
	void setup() {
		gc.enableMouse();
		gc.setLocation(0, 0);
		gc.clear();
		
		try {
			myPicture = ImageIO.read(getClass().getResource(filePath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		imageX = (SCRWIDTH - myPicture.getWidth()) / 2; // 77
		imageY = (SCRHEIGHT - myPicture.getHeight()) / 2; // 175
		System.out.println(myPicture.getWidth());
		System.out.println(myPicture.getHeight());

		displayImage();
		displayDefaultTool();

		console.start();
	}

	/**
	 * the main code of the program
	 */
	CustomGraphicMaker() {
		setup();

		Point[] points;
		Polygon newShapePolygon;
		Shape newShape;
		while (true) {
			// check if updates from console ui
			if (console.getUpdate()) redrawAll();
			if (console.getToolUpdate()) displayDefaultTool();
			mousePointer();

			// main tool check
			if (gc.getMouseButton(0) && mouseUp) {
				if (1 <= console.getTool() && console.getTool() <= 3) {
					points = getPairPoints();
				} else {
					points = getPolyPoints();
				}

				if (console.getTool() == 1 || console.getTool() == 2) {
					newShape = new Shape(
						new Rectangle(
							Math.min(points[0].x, points[1].x), 
							Math.min(points[0].y, points[1].y), 
							Math.abs(points[1].x - points[0].x), 
							Math.abs(points[1].y - points[0].y)
						),
						console.getColor(), console.getTool());
					ShapeTool.draw(gc, newShape);
					console.addShape(newShape);
				} else {
					newShapePolygon = new Polygon();
					for (Point p : points) {
						newShapePolygon.addPoint(p.x, p.y);
					}
					if (console.getTool() == 3) newShape = new Shape(newShapePolygon, console.getLineThickness(), console.getColor());
					else newShape = new Shape(newShapePolygon, console.getColor());
					
					ShapeTool.draw(gc, newShape);
					console.addShape(newShape);
				}
			}
			if (!gc.getMouseButton(0)) mouseUp = true;

			// keyboard controls
			if (keyUp) {
				if (gc.getKeyCode() == 67) { keyUp = false; colorPicker(); }
				if (gc.getKeyCode() == 82) { keyUp = false; redrawAll(); }
				if (gc.getKeyCode() == 77) {
					keyUp = false;
					if (!mouseMotion) {
						gc.enableMouseMotion();
						mouseMotion = true;
					} else {
						gc.disableMouseMotion();
						mouseMotion = false;
					}
				}
			}	
			if (gc.getKeyCode() == 0) keyUp = true;

			if (!console.isAlive()) break;
			gc.sleep(5);
		}
	}

	/**
	 * helper method for displaying the image
	 */
	private void displayImage() {
		gc.drawImage(myPicture, imageX, imageY);
	}

	/**
	 * gets a pair of points
	 * @return		a point[] of the pair
	 */
	private Point[] getPairPoints() {
		Point p1 = new Point(0, 0);
		Point p2;
		// loop to get points
		mouseUp = true;
		boolean isPoint1 = false;
		while (true) {
			mousePointer();
			if (gc.getMouseButton(0) && mouseUp) {
				if (!isPoint1) {
					p1 = new Point(gc.getMouseX(), gc.getMouseY());
					gc.setColor(Color.RED);
					gc.fillRect(gc.getMouseX(), gc.getMouseY(), 1, 1);
					isPoint1 = true;
				} else {
					p2 = new Point(gc.getMouseX(), gc.getMouseY());
					break;
				}
				mouseUp = false;
			}
			if (!gc.getMouseButton(0)) mouseUp = true;
			gc.sleep(5);
		}
		// returns point[]
		mouseUp = false;
		return new Point[] {p1, p2};
	}

	/**
	 * gets as many points as need for a polygon
	 * @return		a list of points
	 */
	private Point[] getPolyPoints() {
		ArrayList<Point> points = new ArrayList<Point>();
		Point lastPoint = new Point(-1, -1);
		mouseUp = true;
		// polygon point loop
		int curX, curY;
		while (true) {
			mousePointer();
			if (gc.getKeyCode() == 80) break;
			
			if (gc.getMouseButton(0) && mouseUp) {
				curX = gc.getMouseX();
				curY = gc.getMouseY();
				lastPoint.x = curX; lastPoint.y = curY;

				gc.setColor(Color.RED);
				gc.fillRect(curX, curY, 1, 1);
				points.add(new Point(curX, curY));
				mouseUp = false;
			}
			if (!gc.getMouseButton(0)) mouseUp = true;
			gc.sleep(5);
		}
		// returns point[]
		Point[] toReturn = new Point[points.size()];
		points.toArray(toReturn);
		return points.toArray(toReturn);
	}

	// /**
	//  * helper method for checking is mouse is at point p
	//  * @param p		the point to check if mouse is at
	//  * @return		returns true is mouse at p, else no
	//  */
	// private void setMouseState() {
	// 	if (!gc.getMouseButton(0)) mouseUp = true;
	// 	// else mouseUp = false;
	// } 

	/**
	 * redraws everything displayed except default shape
	 */
	public void redrawAll() {
		gc.clear();
		displayImage();
		for (Shape s : console.getShapeList()) {
			ShapeTool.draw(gc, s);
		}
		displayDefaultTool();
		console.removeUpdate();
	}

	/**
	 * displays the default tool in the top right
	 */
	private void displayDefaultTool() {
		ShapeTool.draw(gc, new Shape(new Rectangle(0, 0, 100, 100), Color.WHITE, 1));
		Shape newDefaultShape = defaultShapes[console.getTool() - 1];
		newDefaultShape.setColor(console.getColor());
		newDefaultShape.setLineThickness(console.getLineThickness());
		ShapeTool.draw(gc, newDefaultShape);
		console.removeToolUpdate();
	}

	/**
	 * method for color picker
	 */
	private void colorPicker() {
		int getX = gc.getMouseX() - imageX, getY = gc.getMouseY() - imageY;

		if ((getX < 0 || myPicture.getWidth() < getX - 1) || (getY < 0 || myPicture.getHeight() < getY - 1)) {
			console.setColor(Color.WHITE);
			return;
		}
		Color colorNew = new Color(myPicture.getRGB(getX, getY));
		console.setColor(colorNew);

		displayDefaultTool();
	}


	private Point lastMousePosition = new Point(-1, -1);
	private Color lastPointColor = Color.BLACK;
	/**
	 * sets a mouse pointer at mouse position
	 */
	private void mousePointer() {
		if (mouseMotion) {
			gc.setColor(lastPointColor);
			gc.fillRect(lastMousePosition.x, lastMousePosition.y, 1, 1);

			lastMousePosition.x = gc.getMouseX();
			lastMousePosition.y = gc.getMouseY();

			int curX = gc.getMouseX(), curY = gc.getMouseY();
			int getX = curX - imageX, getY = curY - imageY;
			if ((getX < 0 || myPicture.getWidth() < getX + 1) || (getY < 0 || myPicture.getHeight() < getY + 1)) {
				lastPointColor = Color.WHITE;
			} else {
				lastPointColor = new Color(myPicture.getRGB(getX, getY));
			}

			Color opColor = new Color(255 - lastPointColor.getRed(), 255 - lastPointColor.getGreen(), 255 - lastPointColor.getBlue());
			gc.setColor(opColor);
			// gc.setColor(Color.WHITE);
			gc.fillRect(curX, curY, 1, 1);
		}
	}
}