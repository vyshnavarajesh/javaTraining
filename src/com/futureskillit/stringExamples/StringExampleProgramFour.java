package com.futureskillit.stringExamples;

public class StringExampleProgramFour {

	public static void main(String[] args) {
		
		String str = "aaaabbbccdaab";
		//output = a6b4c2
		String output = "";
		
		for(int i=0 ; i<str.length();i++) {
			
				char ch = str.charAt(i);
				int counter = 0;
				boolean flag = false;
			
				for(int k=0; k< i ; k++) {
						if(str.charAt(k) == ch)
						{
							flag = true;
							break;
						}
				}
				
				if(flag) {
					continue;
				}
				
				for(int j=0; j<str.length();j++) {
					if(str.charAt(j) == ch)
						{
							counter++;
						}
					}
				
					if(counter > 1) {
						output = output + ch + counter;
					}
				
				}
		
			System.out.println(output);
		}			
	}
