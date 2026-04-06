package IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class ReadandWriteValidEmails {

	public static void main(String[] args) throws Exception{
		
		FileReader source  = new FileReader("C:\\Input_Output\\Email.txt");
		FileWriter target = new FileWriter("C:\\Input_Output\\ValidEmail.txt");	
		
		BufferedReader br = new BufferedReader(source);
		BufferedWriter bw  = new BufferedWriter(target);
		
		String email = br.readLine();
		
		while (email.endsWith("@gamil.com")){
			   System.out.println(email);
			   bw.write(email);
			   bw.newLine();
		}
		email = br.readLine();
	}
	br.close();
	bw.close();
}

