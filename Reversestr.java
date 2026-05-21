package org.snad;
import java.util.*;

public class Reversestr {
	
	    public static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);

	        //input s="prasad"
	        String s=sc.next();

	        //st=['p','r','a','s','a','d']
	        char[] st=s.toCharArray();

	        //create string builder
	        StringBuilder sb=new StringBuilder();

	        //add to stringbuilder
	        for(int i=st.length-1;i>=0;i--){
	            sb.append(st[i]);

	        }
	        System.out.println(sb);
	        
         sc.close();
	    }
}
