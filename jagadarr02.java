package com.array.proj;

import java.util.Scanner;

public class jagadarr02 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row size");
		int u=sc.nextInt();
		  int [][]arr=new int[u][];
		  System.out.println("enter column 1");
		  int p=sc.nextInt();
		  arr[0]=new int[p];
		  System.out.println("enter column 2");
		  int k=sc.nextInt();
		  arr[1]=new int[k];
		  System.out.println("enter column 3");
		  int l=sc.nextInt();
		  arr[2]=new int[l];
		  
		  for(int i=0;i<arr.length;i++) {
			  for(int j=0;j<arr[i].length;j++) {
				  System.out.println("enter element"+i+""+j);
				  arr[i][j]=sc.nextInt();
				  
			  }
		  }
		  
	
	 for(int i=0;i<arr.length;i++) {
		  for(int j=0;j<arr[i].length;j++) {
			  
			  System.out.println(arr[i][j]);
		  }
	  }
	  
}

}
