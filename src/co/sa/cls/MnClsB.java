package co.sa.cls;

import java.io.IOException;

public class MnClsB {

	public static void main(String[] args) throws IOException {
		FrameDemo fd=new FrameDemo();
		fd.setDefaultCloseOperation(2);
		fd.setVisible(true);
		fd.setSize(300, 300);
		
	}

	private static void methOne() throws IOException {
		ProcessBuilder pb=new ProcessBuilder("C:\\Windows\\System32\\calc.exe","");
		pb.start();
	}

}
