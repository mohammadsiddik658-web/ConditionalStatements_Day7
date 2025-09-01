package com.codegnan.controlstatements;
import java.util.Scanner;
public class Withdrawmoney {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
	System.out.print("Enter Total Amount :");
double A = sc.nextDouble();
System.out.print("Enter withdrawal amount : ");
int W = sc.nextInt();
/*if(W%100!=0) {
System.out.println("enter withdrawal amount in 100");	
}else if (W<=A) {
	double B = A-W;
	System.out.println("Balance : Rs "+B);
}else {
	System.out.println("Insufficient Balance");*/
if(W<=A&&W%100==0) {
	double B = A-W;
	System.out.println("Balance Amount : Rs "+B);
}else {
	if(W<=A&&W%100!=0) {
		System.out.println("Enter Withdrawal amount in multiples of Humdred ");
	}else {
		System.out.println("Insufficient Balance");
	}
}
sc.close();
	}

}
