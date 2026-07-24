package co.sa.cls;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MnClsE {
	public static void main(String[] args) throws IOException {
		Path file1=Paths.get("C://","delhiofficefiles//firstfilea.txt");
		Path file2=Paths.get("C://","delhiofficefiles//secondfilea.txt");
		long val=Files.mismatch(file1, file2);
		System.out.println(val);
		if(val==-1) {
			System.out.println("Content matched they are same");
		}else {
			System.out.println("Content mismatched they are not same");
		}
	}
}
