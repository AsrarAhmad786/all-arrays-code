package com.array.proj;

public class Copy2Darr {

	public static void main(String[] args) {
		 String[][] name={{"asrar","roma","i","love","you"},{"roma","say","realy","ooo","how"},{"then","roma","love","asrar","dil"}};
		 String [][] copyder=name;
		 for(int i=0; i<3;i++) {
			 for(int j=0; j<=4;j++) {
				 System.out.print(copyder[i][j]+"\t");
			 }
		 }

	}

}
