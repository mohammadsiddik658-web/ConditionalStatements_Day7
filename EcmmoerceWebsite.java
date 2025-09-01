package com.codegnan.controlstatements;
import java.util.Scanner;
public class EcmmoerceWebsite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.print("Enter price of product: ");
int P = sc.nextInt();
System.out.print("Select Express or Normal shipping : ");
String S = sc.next();
System.out.println("Mode chosen = "+S);
int T = P<500?P+100:P<1000?P+50:P;
if(S.equalsIgnoreCase("Express")) {
	T=T+200;
	System.out.println("Total Bill : Rs"+T);
		
/*if(S.equalsIgnoreCase("Normal")) {
int T = P<500?P+100:P<1000?P+50:P;
System.out.println("Total Bill : Rs"+T);
	}else {
		int T = P<500?P+300:P<1000?P+250:P+200;	
		System.out.println("Total Bill : Rs"+T);*/
	}else {
		System.out.println("Total Bill : Rs"+T);

	}
sc.close();
}
}