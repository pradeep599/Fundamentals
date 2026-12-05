package com.ExceptionHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionEX {

	public static void main(String[] args) throws IOException {

		
		File f=new File("D:\\Practice UI\\new\\hello.txt");
		try {
			
			f.createNewFile();
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
		FileReader fr=new FileReader("D:\\Practice UI\\new\\hello.txt");
		int i=fr.read();
		
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();
		}
	}
	

}
