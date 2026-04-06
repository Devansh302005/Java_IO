package IO;

import java.io.File;
import java.util.Date;

public class FileInfo {

	public static void main(String[] args) {
	
		//create object of "HelloWorld.txt" file
		File file = new File("C:\\Input_Output\\Hello.txt"); 
		
		//check if file exists
		if (file.exists()) {
			// Name of File 
			System.out.println("Name: " + file.getName());
			
			// Path of File 
			System.out.println("Path: " + file.getAbsolutePath());
			
			// Check access permission
			System.out.println("Access Permission");
			System.out.println("WriteAble: " + file.canWrite());
			System.out.println("ReadAble: " + file.canRead());
			
			// check if it is a directory or a file 
			System.out.println("Is File: " + file.isFile());
			System.out.println("Is Dir: " + file.isDirectory());
			
			// Last modified date of file/directory
			Date d = new Date(file.lastModified());
			System.out.println("Date Modified: " + d);
			
			// Length of file 
			long length = file.length();
			System.out.println("Length: " + length + "bytes");
			
		}else {
			System.out.println("File dose not exists");
		}	    
	}	
}
