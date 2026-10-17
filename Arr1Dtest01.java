package com.array.proj;

import java.util.Scanner;

public class Arr1Dtest01 {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter arry size");
		 int m=sc.nextInt();
		int [] stuid=new int[m];
		  String [] stuname=new String[m];
		  int[] sturoll=new int[m];
		
		  
		  for(int i=0;i<m;i++) {
			  System.out.println("enter stuid"+i);
			  stuid[i]=sc.nextInt();
		   L1: for(int j=0;j<m;j++) {
		    	 System.out.println("enter stuname"+j);
		    	stuname[j]=sc.nextLine();sc.nextLine();
		          for(int k=0;k<m;k++) {
		        	  System.out.println("sturoll"+k); 
		        	  sturoll[k]=sc.nextInt();  
		        	  break L1;
		          }
		          } 
		 }
		
		  for(int i=0;i<m;i++) {
			  System.out.println(" stuid"+stuid[i]);
			 
		   L1: for(int j=0;j<m;j++) {
		    	 System.out.println(" stuname"+stuname[j]);
		    
		          for(int k=0;k<m;k++) {
		        	  System.out.println("sturoll"+ sturoll[k]); 
		        	
		        	  break L1;
		          }
		          } 
		 }
		 
		 
	}

}
