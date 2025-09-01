package com.codegnan.controlstatements;
import java.util.Scanner;
public class ComplexPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.print("Enter Weight of Package in Kilograms: ");
double W = sc.nextDouble();
System.out.print("Enter volume of Package : ");
double V = sc.nextDouble();
System.out.print("Do Package need special handling? ");
String S = sc.next();
System.out.print("Do package need delivery guarentee? ");
String D = sc.next();
double T = W<1?200:W<5?500:1000+(W-5)*100;
if(V>1&&S.equalsIgnoreCase("YEs")&&D.equalsIgnoreCase("Yes")){
	T=T+2000;
	System.out.println("Total Bill : Rs"+T);
}else if(V>1&&S.equalsIgnoreCase("YEs")&&D.equalsIgnoreCase("no")) {
	T=T+1500;
	System.out.println("Total Bill : Rs"+T);
}else if(V>1&&S.equalsIgnoreCase("no")&&D.equalsIgnoreCase("no")) {
	T=T+500;
	System.out.println("Total Bill : Rs"+T);
	}else if(V<=1&&S.equalsIgnoreCase("YEs")&&D.equalsIgnoreCase("no")) {
		T=T+1500;
		System.out.println("Total Bill : Rs"+T);
	}else if(V<=1&&S.equalsIgnoreCase("no")&&D.equalsIgnoreCase("yes")) {
		T=T+500;
		System.out.println("Total Bill : Rs"+T);
	}else if(V<=1&&S.equalsIgnoreCase("YEs")&&D.equalsIgnoreCase("yes")) {
		T=T+1500;
		System.out.println("Total Bill : Rs"+T);
	}else if(V>1&&S.equalsIgnoreCase("no")&&D.equalsIgnoreCase("yes")) {
		T=T+1500;
		System.out.println("Total Bill : Rs"+T);
	}else  {
		System.out.println("Total Bill : Rs"+T);
	}
}
}