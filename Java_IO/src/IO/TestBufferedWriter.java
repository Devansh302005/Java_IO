package IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Writer;

public class TestBufferedWriter {

	public static void main(String[] args) throws Exception{
		
		BufferedWriter file = new BufferedWriter(new 	FileWriter("C:\\Input_Output\\Hello_Java.txt")); 
		
		file.write("publioc calss hello{");
		file.newLine();
		file.write("public static void main(String[] args){");
		file.newLine();
		file.write("System.out.println(\"hello world\");");
		file.newLine();
		file.write("}" + "\n" + "}");
		
		System.out.println("java file write successfully");
		
		file.close();
	}
}
