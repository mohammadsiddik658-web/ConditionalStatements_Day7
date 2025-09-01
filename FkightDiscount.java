package com.codegnan.controlstatements;
import java.util.Scanner;
public class FkightDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
String m = sc.next();
if(m.equals("true")&&(a>12||a<65)) {
	int t = 200-20;
	System.out.println(t);
		}else {
			//(m.equals("false")&&(a<=12||a>65)) 
				int t = 200-50;
				System.out.println(t);
			
		}sc.close();
	}

}
