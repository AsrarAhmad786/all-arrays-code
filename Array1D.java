package com.array.proj;

import java.util.Scanner;

public class Array1D {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter arry size");
		 int size=sc.nextInt();
		 int id[]=new int[size];
		 String name[]=new String [size];
		 int phone[]=new int[size];
		 double fee[]=new double[size];
		 
		 for(int i=0;i<id.length;i++) {
			 L1:for(int j=0;j<name.length;j++) {
				 for(int k=0;k<phone.length;k++) {
					 for(int l=0;l<fee.length;l++) {
						 System.out.println("enter id");
						 id[i]=sc.nextInt();sc.nextLine();
						 System.out.println("enter name");
						 name[j]=sc.nextLine();
						 System.out.println("enter phone");
						 phone[k]=sc.nextInt();
						 System.out.println("enter fee");
						 fee[l]=sc.nextDouble();
						 break L1;
					 }
				 }
			 }
		 }
		 for(int i=0;i<id.length;i++) {
			 L1:for(int j=0;j<name.length;j++) {
				 for(int k=0;k<phone.length;k++) {
					 for(int l=0;l<fee.length;l++) {
						System.out.println("id"+id[i]);
						System.out.println("id"+name[j]);
						System.out.println("id"+phone[k]);
						System.out.println("id"+fee[l]);
						System.out.println("new Student detailsi="+id[i]+"\n************************");
						break L1;
					 }
				 }
			 }
		 }
		 
 

	}

}
