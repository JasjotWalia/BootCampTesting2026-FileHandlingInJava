package FileHandling;

import java.io.*;

public class FileWriting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter mywriter=new FileWriter("D:\\FilesJava\\Jasjot1.txt");
			mywriter.write("Hello,\nWelcome to Coforge!");
			mywriter.close();
			System.out.println("Content written in file.");
		}
		catch(IOException e){
			System.out.println("An error occured");
			e.printStackTrace();
		}
	}

}
