package tools;
/*
 * Shape2.java
 * by Caden
 * Saturday, December 07, 2024
 * Information about the Shape object
 */
//

import java.awt.Color;
import java.awt.Polygon;
import java.awt.Rectangle;

public class Shape {
	private int type;
	private Rectangle rect;
	private Polygon poly;
	private Color col; // all types store color
	private int lineThickness;

	/*
	 * there are 4 types:
	 * 1. rectangle		stores Rectangle
	 * 2. oval				stores Rectangle
	 * 3. line				stores lineThickness, and two points in the Polygon
	 * 4. polygon			stores Polygon
	 */

	/* *********************************************
	 * Constructors
	 * there are constructors to cover all 4 Shape typings
	 * *********************************************/

	/**
	 * init for both the rectangle and oval Shapes
	 * @param rect					the rectangular bound
	 * @param col						the color
	 * @param type					the type, with 1 meaning rectanlge and 2 meaning oval
	 */
	public Shape(Rectangle rect, Color col, int type) {
		this.rect = rect;
		this.col = col;
		this.type = type;
	}
	
	/**
	 * Init for the line Shape
	 * @param line						a polygon of two points
	 * @param lineThickness		the thickness of the line
	 * @param col							the color
	 */
	public Shape(Polygon line, int lineThickness, Color col) {
		poly = line;
		this.lineThickness = lineThickness;
		this.col = col;
		this.type = 3;
	}

	/**
	 * Init for the Polygon Shape
	 * @param poly		the polygon
	 * @param col		the color
	 */
	public Shape(Polygon poly, Color col) {
		this.poly = poly;
		this.col = col;
		this.type = 4;
	}

	/* *********************************************
	 * Getter methods
	 * *********************************************/

	// private int type;
	// private Rectangle rect;
	// private Polygon poly;
	// private Color col;
	// private int lineThickness;

	public int getType() {return type;}
	public Rectangle getRectangle() {return rect;}
	public Polygon getPolygon() {return poly;}
	public Color getColor() {return col;}
	public int getLineThickness() {return lineThickness;}

	/* *********************************************
	 * Setter methods
	 * *********************************************/
	public void setColor(Color col) {this.col = col;}
	public void setLineThickness(int thickness) {this.lineThickness = thickness;}
}
