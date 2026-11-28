package mypack;
import java.io.*;

public class FileDemo {

	public static void main(String[] args) {
		try {
			FileWriter writer= new FileWriter("student.txt");
			writer.write("samiksha\n");
			writer.write("2645\n");
			writer.write("practical\n");
			
			writer.close();
			
			BufferedReader reader= new BufferedReader(new FileReader("student.txt"));
			String line;
			System.out.println("contents:");
			while((line=reader.readLine())!= null) {
				System.out.println(line);
			}
			reader.close();
		}
		catch(IOException e) {
			System.out.println("erroe"+e.getMessage());
		}
		

	}

}
