package FileHandling;

import java.io.File;

public class Get_File_Information {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File obj=new File("D:\\FilesJava\\Jasjot1.txt");
		if(obj.exists()) {
			System.out.println("File Name: "+obj.getName());
			System.out.println("Absolute Path: "+obj.getAbsolutePath());
			System.out.println("Is file writable: "+obj.canWrite());
			System.out.println("Is file readable: "+obj.canRead());
			System.out.println("File Size: "+obj.length()+" bytes");
		}else {
			System.out.println("This file doesnot exists");
		}
	}

}
