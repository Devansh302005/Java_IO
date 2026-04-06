package IO_Serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;

public class TestAccountSerailization {

	public static void main(String[] args) throws Exception, IOException{
		
		Account a = new Account ("8877744485888", 456660.45);
		
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("C:\\Input_Output\\Account.txt"));
		
		out.writeObject(a);
		
		out.close();
		System.out.println("object serialized successfully");
		 
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("C:\\Input_Output\\Account.txt"));
		
		
		System.out.println("object serialized successfully");
		
		in.close();
	}
}
