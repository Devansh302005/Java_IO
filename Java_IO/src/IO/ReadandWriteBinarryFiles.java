package IO;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;

public class ReadandWriteBinarryFiles {

	public static void main(String[] args) throws IOException {

		String source = "C:\\Users\\Vedansh\\Desktop\\Cars\\1000117871.jpg";
		String target = "C:\\Input_Output\\1000117871.jpg";

		FileInputStream in = new FileInputStream(source);
		FileOutputStream out = new FileOutputStream(target);

		int count = in.read();

		while (count != 1) {
			System.out.println(count);
			out.write(count);
			count = in.read();
		}

		System.out.println("sucessfully");
		in.close();
		out.close();
	}
}
