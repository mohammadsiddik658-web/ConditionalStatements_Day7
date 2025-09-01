package com.codegnan.controlstatements;
import java.util.Scanner;
public class GradeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
System.out.print("enter total marks : ");
	int marks = sc.nextInt();
	if(marks>=90) {
		System.out.println("Grade A");
	}else {
		if(marks>=80) {
			System.out.println("Grade B");	
		}else {
			if(marks>=70) {
				System.out.println("Grade C");
			}else
				System.out.println("Fail");
		}
	}sc.close();
	}

}
