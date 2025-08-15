/*
 * ConsoleUI.java
 * by Caden
 * Friday, December 06, 2024
 * The console UI for the custom graphic maker
 */
//

import java.awt.Color;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter; 
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import tools.Shape;
import tools.ShapeTool;

public class ConsoleUI extends Thread {
	private ArrayList<Shape> shapeList = new ArrayList<Shape>();
	private Scanner input = new Scanner(System.in);
	private File userFile;
	private String fileName;
	private int tool = 1;
	private Color col = new Color(0, 0, 0);
	private int lineThickness = 1;
	private String directory = "src/saved_drawings/";
	private boolean update = false;
	private boolean toolUpdate = false;

	/* *********************************************
	 * the most important methods are here up top
	 * *********************************************/

	/**
	 * the thread for the ConsoleUI
	 */
	public void run() {
		System.out.println("----- Welcome the to Custom Graphic Maker! -----\n" + //
						"the Graphics Console can be used to draw over the displayed image\n" + //
						"the ConsoleUI can be used to manage saved data, do actions, and change settings\n" + //
						"begin by opening or creating a file to store the drawing data\n" + //
						"");

		// get a file to work with
		System.out.println("enter file name without extension");
		System.out.print("> ");
		fileName = input.nextLine() + ".csv";
		// fileName = "text.csv";

		// catching IOexception from file handling
		try {
			userFile = new File(directory + fileName);

			// either creates newfile, or opens existing one
			if (userFile.createNewFile()) {
				System.out.println("File created: " + fileName);
			} else {
				System.out.println("Opened: " + fileName);
				String[] record; // looks though every line in file and adds it to shapelist as a shape

				CSVReader reader = new CSVReader(new FileReader(userFile));
				while ((record = reader.readNext()) != null) {
					if (record.length < 2) continue;
					shapeList.add(ShapeTool.getShapeFrom(record));
				}
				System.out.println("--Retrived shapes");
				reader.close();
			}
			
			update = true;

			System.out.println();
			System.out.println("use 'help' to see a list of commands");

			consoleLoop(); // the main console loop

			// saveTo()
			System.out.println("thank you for using this program, goodbye");

		} catch (IOException e) {
			// catching file error
			System.out.println("An error has occured");
			e.printStackTrace();
		}
	}

	/**
	 * the main loop of the console usage
	 */
	private void consoleLoop() {
		boolean loopRunning = true;
		while (loopRunning) {
			System.out.print("> ");
			String inputString = input.nextLine();
			String[] tokens = inputString.split(" ");
			if (tokens.length == 0) continue;

			if (tokens.length == 1) {
				switch (tokens[0]) {
					case "v": viewShapes(); break;
					case "help": printHelp(); break;
					case "count": printCount(); break;
					case "u": undoUpTo(); break;
					case "saveto": saveTo(); break;
					case "check": userCheck(); break;
					case "quit": {
						saveTo();
						loopRunning = false; 
						break;
					}
					default: printInvalid(tokens[0]); break;
				}
			} else if (tokens.length == 2) {
				switch (tokens[0]) {
					case "v": viewShapes(tokens[1]); break;
					case "d": deleteShape(tokens[1]); break;
					case "u": undoUpTo(tokens[1]); break;
					case "saveas": saveAs(tokens[1]); break;
					case "t": selectTool(tokens[1]); break;
					case "c": selectColor(tokens[1]); break;
					case "a": selectAlpha(tokens[1]); break;
					case "lt": selectLineThickness(tokens[1]); break;
					default: printInvalid(inputString); break;
				}
			} else {
				printInvalid(inputString);
			}
			System.out.println();
		}
	}

	/* *********************************************
	 * Console Methods
	 * *********************************************/

	/**
	 * helper method for printing error message
	 * @param text		the invalid token
	 */
	private void printInvalid(String text) {
		System.out.printf("invalid argument '%s' , use 'help' to see a list of commands%n", text);
	}

	/**
	 * helper method to check is string is valid int
	 * @param text		the text to check
	 * @return returns true if text is a valid int, else false
	 */
	private boolean isInt(String text) {
		Scanner sc = new Scanner(text);
		if (!sc.hasNextInt()) {
			sc.close();
			return false;
		};
		sc.nextInt();
		boolean toReturn = !sc.hasNext();
		sc.close();
		return toReturn;
	}

	/**
	 * prints out all commands
	 */
	private void printHelp() {
		System.out.println("commands:\n" + //
						"save state tools\n" + //
						"  count - get shape count\n" + //
						"  v - view all shapes" + //
						"  v {n} - view the last n shapes\n" + //
						"  d {n} - delete the nth last shape\n" + //
						"  u - undos last shape\n" + //
						"  u {n} - undos up to the last n shapes\n" + //
						"  saveto - saves the current shapes to the current file\n" + //
						"  saveas {filename} - saves the current shapes to new file of filename (without extension)\n" + //
						"  quit - saves and quits the program\n" + //
						"user interface tools\n" + //
						"  check - display tool, rgba value, and line thickness\n" + //
						"  t {[r]ect, [o]val, [l]ine, [p]olygon} - set tool\n" + //
						"  c {rgb or rgba} - set color // ex. 255,0,0 or 255,0,0,50\n" + //
						"  a {n} - set rgba alpha value to n\n" + //
						"  lt {n} - set line thickness to n");
	}

	/**
	 * prints the count of the shapes in shape list
	 */
	private void printCount() {
		System.out.printf("there are %d shapes in the shape list%n", shapeList.size());
	}

	/**
	 * views the all the shapes in shape list
	 */
	private void viewShapes() {
		System.out.printf("all the %d shapes in the shape list, ranked soonest to latest:%n", shapeList.size());
		for (int i = 0; i < shapeList.size(); i++) {
			System.out.printf("  %d. %s%n", i + 1, ShapeTool.getString(shapeList.get(shapeList.size() - 1 - i)));
		}
	}

	/**
	 * views the last n shapes
	 * @param token		str amount of shapes to view
	 */
	private void viewShapes(String token) {
		if (!isInt(token)) {printInvalid(token); return;}
		int shapeGet = Integer.parseInt(token); // the numer of shapes to get

		if (shapeGet < 1) {printInvalid(token); return;}
		
		if (shapeGet > shapeList.size()) {
			System.out.printf("there are only %d shapes%n", shapeList.size());
			shapeGet = shapeList.size();
		};

		// displaying shapes
		System.out.printf("last %d shapes, ranked soonest to latest:%n", shapeGet);
		for (int i = 0; i < shapeGet; i++) {
			System.out.printf("  %d. %s%n", i + 1, ShapeTool.getString(shapeList.get(shapeList.size() - 1 - i)));
		}
	}

	/**
	 * deletes a given shape
	 * @param token		str number of shape to delete
	 */
	private void deleteShape(String token) {
		if (!isInt(token)) {printInvalid(token); return;}
		int shapeDelete = Integer.parseInt(token); // numer of the shape to delete

		if (shapeDelete > shapeList.size() || shapeDelete < 1) {printInvalid(token); return;}
		System.out.printf("deleted -- %s%n", ShapeTool.getString(shapeList.remove(shapeList.size() - shapeDelete)));
		update = true;
	}

	/**
	 * undos the last shape
	 */
	private void undoUpTo() {
		System.out.println("attempting undo");
		deleteShape("1");
	} 

	/**
	 * undos up to a given amount of shapes
	 * @param token		the amount of shapes to undo
	 */
	private void undoUpTo(String token) {
		if (!isInt(token)) {printInvalid(token); return;}
		int shapeUndo = Integer.parseInt(token); // amount of shapes to undo

		if (shapeUndo < 1) {printInvalid(token); return;}
		
		if (shapeUndo > shapeList.size()) {
			System.out.printf("there are only %d shapes%n", shapeList.size());
			shapeUndo = shapeList.size();
		};

		// System.out.print("confirm undo [YES] > ");
		// if (!input.nextLine().equals("YES")) return;

		// displaying shapes
		System.out.printf("undoing last %d shapes, ranked soonest to latest:%n", shapeUndo);
		for (int i = 0; i < shapeUndo; i++) {
			System.out.printf("  %d. %s%n", i + 1, ShapeTool.getString(shapeList.remove(shapeList.size() - 1)));
		}
		update = true;
	} 

	/**
	 * saves drawing to current file
	 */
	private void saveTo() {
		try {
			CSVWriter writer = new CSVWriter(new FileWriter(userFile));

			for (Shape s : shapeList) {
				writer.writeNext(ShapeTool.getCSVString(s));
			}
			writer.close();
			System.out.println("current drawing saved to " + fileName);

		} catch (IOException e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}
	}

	/**
	 * saves drawing to given file
	 * @param token		the name of the file to save to (without extension)
	 */
	private void saveAs(String token) {
		File toCreate = new File(directory + token + ".csv");
		if (toCreate.exists()) {printInvalid(token); return;}

		try {
			toCreate.createNewFile();
			CSVWriter writer = new CSVWriter(new FileWriter(toCreate));

			for (Shape s : shapeList) {
				writer.writeNext(ShapeTool.getCSVString(s));
			}
			writer.close();
			System.out.println("current drawing saved to " + toCreate);

		} catch (IOException e) {
			System.out.println("An error occured");
			e.printStackTrace();
		}
	}

	/**
	 * display the users current tools
	 */
	private void userCheck() {
		System.out.printf("tool is %s%n", ShapeTool.typeNames.get(tool));
		System.out.printf("Color is (%d, %d, %d, %d)%n", col.getRed(), col.getGreen(), col.getBlue(), col.getAlpha());
		System.out.printf("line thickness is %d%n", lineThickness);
	}

	/**
	 * selects a tool for user
	 * @param token
	 */
	private void selectTool(String token) {
		String toolNames = "rolp";
		if (token.length() != 1 || !toolNames.contains(token)) {printInvalid(token); return;}

		if (toolNames.contains(token)) {
			tool = toolNames.indexOf(token) + 1;
			System.out.printf("tool is %s%n", ShapeTool.typeNames.get(tool));
		}

		if (token.equals("p")) System.out.println("your polygon ends with a right click");
		toolUpdate = true;
		// TODO add eye dropper tool
	}

	/**
	 * sets color to new rgb or rgba color
	 * @param token			color to set
	 */
	private void selectColor(String token) {
		String[] colorStrings = token.split(",");
		int[] colorValues = new int[colorStrings.length];

		for (int i = 0; i < colorStrings.length; i++) {
			if (!isInt(colorStrings[i])) {printInvalid(token); return;}
			colorValues[i] = Integer.parseInt(colorStrings[i]);
			if (colorValues[i] < 0 || 255 < colorValues[i]) {printInvalid(token); return;}
		}
		if (!(colorValues.length == 3 || colorValues.length == 4)) {printInvalid(token); return;}

		if (colorValues.length == 3) {
			col = new Color(colorValues[0], colorValues[1], colorValues[2], col.getAlpha());
		} else {
			col = new Color(colorValues[0], colorValues[1], colorValues[2], colorValues[3]);
		}
		System.out.printf("color set to %s%n", token);
		toolUpdate = true;
	}

	/**
	 * sets a new alpha value
	 * @param token		the alpha value to set
	 */
	private void selectAlpha(String token) {
		if (!isInt(token)) {printInvalid(token); return;}
		int newAlpha = Integer.parseInt(token);
		if (newAlpha < 0 || 225 < newAlpha) {printInvalid(token); return;}

		col = new Color(col.getRed(), col.getBlue(), col.getGreen(), newAlpha);
		System.out.printf("alpha set to %s%n", token);
		toolUpdate = true;
	}

	/**
	 * sets a new line thickness
	 * @param token		the alpha value to set
	 */
	private void selectLineThickness(String token) {
		if (!isInt(token)) {printInvalid(token); return;}
		int newThickness = Integer.parseInt(token);
		if (newThickness < 0) {printInvalid(token); return;}

		lineThickness = newThickness;
		System.out.printf("line thickness set to %s%n", token);
		toolUpdate = true;
	}

	/* *********************************************
	 * Getter methods
	 * *********************************************/

	// private ArrayList<Shape> shapeList = new ArrayList<Shape>();
	// private int tool = 1;
	// private Color col = new Color(0, 0, 0);
	// private int lineThickness = 1;
	// private boolean update = false;
	// private boolean toolUpdate = false;
	// private boolean consoleRunning = true;

	public ArrayList<Shape> getShapeList() {return shapeList;}
	public int getTool() {return tool;}
	public Color getColor() {return col;}
	public int getLineThickness() {return lineThickness;}
	public boolean getUpdate() {return update;}
	public boolean getToolUpdate() {return toolUpdate;}

	/* *********************************************
	 * Modifier methods
	 * *********************************************/

	public void addShape(Shape s) {shapeList.add(s);}
	public void removeUpdate() {update = false;}
	public void removeToolUpdate() {toolUpdate = false;}
	public void setColor(Color c) {col = c;}

}

