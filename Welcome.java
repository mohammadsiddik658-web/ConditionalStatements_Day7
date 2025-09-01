package com.codegnan.controlstatements;
import java.util.Scanner;
public class Welcome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.print("Enter city name : ");
String C = sc.nextLine();
if(C.equalsIgnoreCase("hyderabad")) {
	System.out.println("hello hyderabadi ..... adaab ");
}else {
	if(C.equalsIgnoreCase("bangalore")) {
		System.out.println("hello kannadiga ..... namaskar ");
}else {
	if(C.equalsIgnoreCase("chennai")) {
		System.out.println("hello madrasi..... vanakkam ");
}else {
	System.out.println("hello sir");
}
	}

	}sc.close();
}
}