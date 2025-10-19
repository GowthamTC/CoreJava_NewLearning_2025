package org.string;

public class StringAndTypes {
	public static void main(String[] args) {
		
		String s1= "Gowtham Tamilmani";
		
		String s2= "GowthaM TamilMani";
		
		String s3="   Gowtham Tamilmani   ";
		
		boolean equals = s1.equals(s2);
		System.out.println(equals);
		
		boolean equalsIgnoreCase = s1.equalsIgnoreCase(s2);
		System.out.println(equalsIgnoreCase);
		
		int compareTo = s1.compareTo(s2);
		System.out.println(compareTo);
		
		String replace = s1.replace('o','U');
		System.out.println(replace);
		
		
		System.out.println(s3);
		String trim = s3.trim();
		System.out.println(trim);
	}
	
	

}
