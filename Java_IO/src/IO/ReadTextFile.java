package IO;

import java.io.FileReader;

public class ReadTextFile {

	public static void main(String[] args) throws Exception{
		
		// read single character only as int
		FileReader file = new FileReader("C:\\Input_Output\\Hello.txt");
		
		int i = file.read(); // read single char as int
		
		while (i != -1) {
			System.out.println((char) i +" = " + i);
			i = file.read(); // read again
		}
		file.close();
	}	
}
