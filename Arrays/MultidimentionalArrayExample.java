package com.Arrays;

public class MultidimentionalArrayExample {

	public static void main(String[] args) {
		//datatype variablename[row][column]=new datatype[][];
		String array1[][]=new String[4][4];
		array1[0][0]="hyderabad";
		array1[0][1]="dilsukhnagar";
		array1[1][0]="ameerpet";
		array1[1][1]="telanagan";
		  System.out.println(array1[0][0]);
		  System.out.println(array1[0][1]);
		  System.out.println(array1[1][0]);
		  System.out.println(array1[1][1]);
		  
		  System.out.println("#######################");

		  for(int i=0;i<=1;i++) {
			  for(int j=0;j<=1
					  ;j++) {
				  System.out.println(array1[i][j]);
			  }
		  }
	}
	

}
