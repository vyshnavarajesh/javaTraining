package com.futureskillit.exceptions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionsExample3 {

	public static void main(String[] args) {
		
		// File
		//FileInputStream
		//BufferedInputStream
		
		System.out.println("Opening a file");
		
		try {
			FileInputStream f = new FileInputStream("file.txt");
			System.out.println("Opening a file");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Closing a file");

	}

}
