 package com.array.proj;

import java.util.Scanner;

public class Arr2D01 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter arrray row");
		int n=sc.nextInt();
		System.out.println("enter arrray collum");
		int m=sc.nextInt();
		 int[][] roll=new int [n][m];
		 String [][] name=new String [n][m];
		 
		  for(int i=0;i<n;i++) {
			 L1: for(int j=0;j<m;j++) {
				  for(int k=0;k<n;k++){
					  for(int l=0;l<m;l++){
				  
				  System.out.println("enter elementroll"+"row"+i+"column"+j);
				  roll[i] [j]=sc.nextInt(); sc.nextLine();
				  System.out.println("enter element name"+"row"+k+"column"+l);
				  name[k][l]=sc.nextLine();
				  break L1;
				  
			  }
					  }
				  }
				  }
			 
		  

	
	
	 for(int i=0;i<n;i++) {
		  L1:for(int j=0;j<m;j++) {
			  for(int k=0;k<n;k++){
				  for(int l=0;l<m;l++){
			  System.out.println("");
			  System.out.println("rollno\t\t\t"+i+1+"\t\t"+roll[i][j]);
			  System.out.println("");
			  System.out.println("class\t\t"+k+1+name[k][l]);
			  break L1;
		  }}}
	  }

}


}
