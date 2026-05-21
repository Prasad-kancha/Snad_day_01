package org.snad;

import java.util.*;
public class Prime {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int cnt=0;
	for(int i=2;i<Math.sqrt(n);i++) {
		if(n%i == 0) {
			cnt++;
		}
	}
	if(cnt==0) {
		System.out.println("Prime number");
	}else {
		System.out.println("not a Prime number");
	}
	sc.close();
}
}
