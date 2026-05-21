package org.snad;
import java.util.*;

public class Largestofthree {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt(), b=sc.nextInt(), c=sc.nextInt();
	if(a>b && a>c) {
		System.out.println("greatest number is "+ a );
	}else if(b>a && b>c) {
		System.out.println("greatest number is "+ b );
	}else {
         System.out.println("greatest number is "+ c );      
	}
	
	sc.close();
}
}
