package FileHandling;

import java.io.*;

public class CreateFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			File myObj=new File("D:\\FilesJava\\Jasjot1.txt");
			if(myObj.createNewFile()) {
				System.out.println("File created: "+myObj.getName());
				System.out.println("File path: "+myObj.getAbsolutePath());
			}else {
				System.out.println("File already exists!");
			}
			
		}
		catch(IOException e){
			System.out.println("An error occured");
			e.printStackTrace();
		}
	}

}
