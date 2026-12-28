package com.futureskillit.stringExamples;


public class StringExampleFive {

	public static void main(String[] args) {
		
		String str = "aaaabbbccdaab";
		//output = a6b4c2
		String output = "";
		
		for(int i=0 ; i<str.length();i++) {
			
				char ch = str.charAt(i);
				int counter = 0;
				
				//Skip existing characters
				if(str.indexOf(ch) != i) {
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
