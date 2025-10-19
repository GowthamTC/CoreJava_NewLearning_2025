package org.string;

public class stringType {
	
	public static void main(String[] args) {
		// literal string                               Duplicate store in same Memory
		
		String s1="Tamil";                             // Memory stored in string pool constant
		String s2="Tamil";
		
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		
	// Non literal string 
		 
		// Syntax for non-literal string              Different memory for duplicate string 
		                                              // Memory stored in heep memory 
		String s3=new String("India");
		String s4=new String("India");
		
		System.out.println(System.identityHashCode(s3));
		System.out.println(System.identityHashCode(s4));
		
		// immutable string 
		                                               // To join two string wtih concate method
		String s5="The";
		String s6="Great";
		
		s5=s5.concat(s6);
		System.out.println(System.identityHashCode(s5));
		
		
		
		
		
	}

}
