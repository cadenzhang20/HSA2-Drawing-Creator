package results;


import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

import com.opencsv.CSVReader;

import hsa2.GraphicsConsole;
import tools.Shape;
import tools.ShapeTool;

public class Display {
	public static void main(String[] args) {
		new Display();
	}

	GraphicsConsole gc = new GraphicsConsole(800, 600, "Drawings");

	Display() {
		String directoryPath = "src/saved_drawings";
		File directory = new File(directoryPath);
		File[] files = directory.listFiles();
		Arrays.sort(files);

		try {
			FileWriter writer = new FileWriter("src/results/result_hsa2.java");

			writer.write("package results;\n" + //
								"\n" + //
								"import hsa2.GraphicsConsole;\n" + //
								"import java.awt.Color;\n" + //
								"\n" + //
								"public class result_hsa2 {\n" + //
								"\tpublic static void main(String[] args) {\n" + //
								"\t\tnew result_hsa2();\n" + //
								"\t}\n" + //
								"\n" + //
								"\tGraphicsConsole gc = new GraphicsConsole(800, 600, \"Drawings\");\n" + //
								"\n" + //
								"\tresult_hsa2() {\n");

			for (File file : files) {
				if (file.getName().equals("test.csv") || file.getName().equals("total.csv")) continue;
				// if (!file.getName().equals("p91_frontPeople.csv")) continue;
	
				System.out.println(file.getName());
				String[] record;
	
				try {
					CSVReader reader = new CSVReader(new FileReader(file));
					Shape curShape;
					while ((record = reader.readNext()) != null) {
						if (record.length < 2) continue;
						curShape = ShapeTool.getShapeFrom(record);
						ShapeTool.draw(gc, curShape);

						String javaString = ShapeTool.getJavaTest(curShape);
						System.out.println(javaString);
						writer.write(javaString);
					}
					reader.close();
					
				} catch (IOException e) {
					e.printStackTrace();
				}

				writer.write(String.format("\n\t\t/* *********************************************\n" + //
										"\t\t * %s\n" + //
										"\t\t * *********************************************/\n\n", file.getName()));
			} 

			writer.write("\t}\n" + //
								"}");
			writer.close();
		} catch (IOException outerError) {
			outerError.printStackTrace();
		}
		
	}
}