package FileHandling;

import java.io.*;
import java.util.Scanner;

public class FileReader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			File myobj=new File("D:\\FilesJava\\Jasjot1.txt");
			Scanner myreader=new Scanner(myobj);
			
			while(myreader.hasNextLine()) {
				String data=myreader.nextLine();
				System.out.println(data);
			}
			myreader.close();
		}
		catch(IOException e){
			System.out.println("An error occured");
			e.printStackTrace();
		}
	

	}
}
