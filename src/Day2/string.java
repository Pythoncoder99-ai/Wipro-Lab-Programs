package Day2;

import java.util.Scanner;

public class string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String s1="Welcome";
//		System.out.println(s1);
//		
//		String s2= new String("Welcme 2");
//		System.out.println(s2);
		String s1="Welcome";
		System.out.println(s1);
		
		System.out.println(s1.length()); //Finding length of the string.
		
		//Concatination of two strings.
		String s2=new String("Welcome to python");
		System.out.println(s1+" " +s2);
		System.out.println(s1.concat(s2));
		
		String s3=new String("			welcome to python				");
		System.out.println(s3.trim()); //remove extra spaces from the string.
		
		System.out.println(s2.charAt(0)); //find the element name by declaring the character position.
		System.out.println(s2.charAt(6));// get the given character based on the position specified.
		
		// contains: check the containt of element and written true.
		
		System.out.println(s3.contains(s3));// whether the given chars/
		System.out.println(s2.equals(s3)); // check for two strings are equals are not.
		System.out.println(s2.equalsIgnoreCase(s3)); // check for same char in both the strings
		System.out.println(s2.contentEquals(s3)); // same as equalcaseIgnore.
		System.out.println(s2.replace("python", "AI")); // replaces the string with another new string.
		System.out.println(s2.replace('e', 'o'));
		System.out.println(s2.substring(1)); // based on the index value the string will be displayed.
		System.out.println(s2.toUpperCase());
		System.out.println(s2.toLowerCase());
		
		
		String a="Testing tool";
		String s[]=a.split(",");
		System.out.println(a.toString());
		
		// Write a program to reverse a string without using function.
		
//		Scanner sc=new Scanner(System.in);
//		String S="Numbers";
//		String rev="";
//		for(int i=S.length()-1;i>=0;i++) {
//			rev+=S.charAt(i);
//		}
//		System.out.println(rev);
		
		StringBuilder str= new StringBuilder("balu");
		StringBuffer str1= new StringBuffer("balu123");

		System.out.println(str);
		System.out.println(str.reverse());
		System.out.println(str1.reverse());
	}

}
