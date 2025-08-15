package tools;
/*
 * ShapeTool.java
 * by Caden
 * Friday, December 06, 2024
 * An class for manipulating and using Shape objects
 */
//

import java.awt.Color;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.util.Arrays;
import java.util.Map;

import hsa2.GraphicsConsole;

public class ShapeTool {
	public static Map<Integer, String> typeNames = Map.of(
		1, "rectangle",
		2, "oval",
		3, "line",
		4, "polygon"
	);

	/**
	 * a smaller named method for readability
	 * @param str		string to convert
	 * @return			int conversion
	 */
	private static int intOf(String str) {
		return Integer.parseInt(str);
	}

	/**
	 * Gets a shape from an array of tokens parsed out by the csv file reader
	 * @param gc					the graphics console to pass into the shape
	 * @param shapeText		the String[] to parse a shape from
	 * @return						returns the corresponding shape
	 */
	public static Shape getShapeFrom(String[] shapeText) {
		String[] colorValues = shapeText[1].split("\\|");
		Color col = new Color(intOf(colorValues[0]), intOf(colorValues[1]), intOf(colorValues[2]), intOf(colorValues[3]));

		Shape parseShape = null;
		int type = Integer.parseInt(shapeText[0]);
		int[] xPoints, yPoints;
		switch (type) {
			case 1:
			case 2:
				Rectangle rect = new Rectangle(intOf(shapeText[2]), intOf(shapeText[3]), intOf(shapeText[4]), intOf(shapeText[5]));
				try {
					parseShape = new Shape(rect, col, type);
				} catch (Exception e) {
					e.printStackTrace();
				}
				break;

			case 3:
				xPoints = new int[] {intOf(shapeText[3]), intOf(shapeText[5])};
				yPoints = new int[] {intOf(shapeText[4]), intOf(shapeText[6])};
				Polygon line = new Polygon(xPoints, yPoints, 2);
				parseShape = new Shape(line, intOf(shapeText[2]), col);
				break;

			case 4:
				int pointCount = intOf(shapeText[2]);
				xPoints = new int[pointCount];
				yPoints = new int[pointCount];
				for (int i = 0; i < pointCount; i++) {
					String[] point = shapeText[i + 3].split("\\|");
					xPoints[i] = intOf(point[0]);
					yPoints[i] = intOf(point[1]);
				}
				parseShape = new Shape(new Polygon(xPoints, yPoints, pointCount), col);
				break;

			default:
				System.out.println("An error has occured");
				break;
		}

		return parseShape;
	}

	/**
	 * draws a shape to the grahpics console
	 * @param s
	 */
	public static void draw(GraphicsConsole gc, Shape s) {
		int type = s.getType();
		Rectangle rect = s.getRectangle();
		Polygon poly = s.getPolygon();
		gc.setColor(s.getColor());
		
		switch (type) {
			case 1:
				gc.fillRect(
					(int) rect.getMinX(),
					(int) rect.getMinY(), 
					(int) rect.getWidth(),
					(int) rect.getHeight()
				);
				break;

			case 2:
				gc.fillOval(
					(int) rect.getMinX(),
					(int) rect.getMinY(), 
					(int) rect.getWidth(),
					(int) rect.getHeight()
				);
				break;

			case 3:
				gc.setStroke(s.getLineThickness());
				gc.drawLine(poly.xpoints[0], poly.ypoints[0], poly.xpoints[1], poly.ypoints[1]);
				break;
		
			case 4:
				gc.fillPolygon(s.getPolygon());
				break;

			default:
				System.out.println("An error has occured");
				break;
		}
	}

	/**
	 * gets a String of the Shape for CSV file
	 * @return		String for a CSV file
	 */
	public static String[] getCSVString(Shape s) {
		int type = s.getType();
		Color col = s.getColor();
		Rectangle rect = s.getRectangle();
		Polygon poly = s.getPolygon();


		switch (type) {
			case 1:
			case 2:
				// type, color(r,g,b), x, y, width, height
				return String.format("%d,%d|%d|%d|%d,%d,%d,%d,%d", 
					type, 
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					rect.x, rect.y,
					rect.width, rect.height
					).split(",");
			case 3:
				// type, color(r,g,b), line thickness, x start, y start, x end, y end
				return String.format("%d,%d|%d|%d|%d,%d,%d,%d,%d,%d", 
					type, 
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					s.getLineThickness(),
					poly.xpoints[0], poly.ypoints[0], 
					poly.xpoints[1], poly.ypoints[1]
					).split(",");
			case 4:
				// type, color(r,g,b), point count, (x1, y1), (x2, y2), ...
				String toReturn = String.format("%d,%d|%d|%d|%d,%d",
					type, 
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					poly.npoints
				);
				// adds all points to the string
				for (int i = 0; i < poly.npoints; i++) {
					toReturn += String.format(",%d|%d", poly.xpoints[i], poly.ypoints[i]);
				}
				return toReturn.split(",");
		
			default:
				System.out.println("An error has occured");
				return null;
		}
	}

	/**
	 * gets a String of the Shape for user display
	 * @return		simple string of shape
	 */
	public static String getString(Shape s) {
		int type = s.getType();
		Color col = s.getColor();
		Rectangle rect = s.getRectangle();
		Polygon poly = s.getPolygon();

		switch (type) {
			case 1:
				return String.format("Rectangle at (%d,%d) with bound (%d,%d), rgb(%d,%d,%d)", 
					rect.x, rect.y,
					rect.width, rect.height,
					col.getRed(), col.getBlue(), col.getGreen()
				);
			case 2:
				return String.format("Oval at (%d,%d) with bound (%d,%d), rgb(%d,%d,%d)", 
					rect.x, rect.y,
					rect.width, rect.height,
					col.getRed(), col.getBlue(), col.getGreen()
				);
			case 3:
				return String.format("Line from (%d,%d) to (%d,%d) with %d thickness, rgb(%d,%d,%d)", 
					poly.xpoints[0], poly.ypoints[0], 
					poly.xpoints[1], poly.ypoints[1],
					s.getLineThickness(),
					col.getRed(), col.getBlue(), col.getGreen()
					);
			case 4:
				String toReturn = "Polygon {";
				// adds all points to the string
				for (int i = 0; i < poly.npoints; i++) {
					toReturn += String.format("(%d,%d),", poly.xpoints[i], poly.ypoints[i]);
				}
				toReturn += String.format("}, rgb(%d,%d,%d)", col.getRed(), col.getBlue(), col.getGreen());
				return toReturn;
		
			default:
				System.out.println("An error has occured");
				return null;
		}
	}

	public static String getJavaTest(Shape s) {
		int type = s.getType();
		Color col = s.getColor();
		Rectangle rect = s.getRectangle();
		Polygon poly = s.getPolygon();

		switch (type) {
			case 1:
				return String.format(
					"\t\tgc.setColor(new Color(%d, %d, %d, %d));\n" +
					"\t\tgc.fillRect(%d, %d, %d ,%d);\n", 
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					rect.x - 77, rect.y - 175,
					rect.width, rect.height
					);
			case 2:
				return String.format(
					"\t\tgc.setColor(new Color(%d, %d, %d, %d));\n" +
					"\t\tgc.fillOval(%d, %d, %d ,%d);\n", 
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					rect.x - 77, rect.y - 175,
					rect.width, rect.height
					);
			case 3:
				return String.format(
					"\t\tgc.setColor(new Color(%d, %d, %d, %d));\n" +
					"\t\tgc.setStroke(%d);\n" +
					"\t\tgc.drawLine(%d, %d, %d ,%d);\n",
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					s.getLineThickness(),
					poly.xpoints[0] - 77, poly.ypoints[0] - 175, 
					poly.xpoints[1] - 77, poly.ypoints[1] - 175
					);
			case 4:
				for (int i = 0; i < poly.npoints; i++) {
					poly.xpoints[i] -= 77;
					poly.ypoints[i] -= 175;
				}
				String pointsX = Arrays.toString(poly.xpoints);
				String pointsY = Arrays.toString(poly.ypoints);
				return String.format(
					"\t\tgc.setColor(new Color(%d, %d, %d, %d));\n" +
					"\t\tgc.fillPolygon(\n" +
					"\t\t\tnew int[] {%s}, \n" +
					"\t\t\tnew int[] {%s}, \n" +
					"\t\t\t%d);\n",
					col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha(),
					pointsX.substring(1, pointsX.length() - 1), 
					pointsY.substring(1, pointsY.length() - 1),
					poly.npoints
					);
			default:
				System.out.println("An error has occured");
				return null;
		}
	}
}
