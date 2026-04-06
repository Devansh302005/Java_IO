package IO;

import java.io.FileWriter;

public class WriteTextFile {

	public static void main(String[] args) throws Exception{
		
		// FileWriter file = new FileWriter("D://IO//Sun.txt");
		FileWriter file = new FileWriter("C:\\Input_Output\\Hello.txt");
		
		file.write( "Hello Rays" );
		
		System.out.println("text data write successfully");
		
		file.close();
	}
}
