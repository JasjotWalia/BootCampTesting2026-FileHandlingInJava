package FileHandling;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File obj=new File("D:\\FilesJava\\Jasjot1.csv");
		if(obj.delete()) {
			System.out.println("Deleted the file: "+obj.getName());
		}else {
			System.out.println("File already deleted");
		}
	}

}
