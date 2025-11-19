package com.ControlFlowStatements;

public class JumpingStatement {

	public static void main(String[] args) {
		
		//break statement
		
//     for(int i=1;i<=5;i++) 
//     {
//    	 if(i==3) 
//    	 {
//	break;
//     }
//    else {
//    		
//    	System.out.println(i);
//    			
//    	 }
//     }
		
		
		//continue statement
		
//		 for(int i=1;i<=5;i++) 
//	     {
//	    	 if(i==3) 
//	    	 {
//		continue;
//	     }
//	    else {
//	    		
//	    	System.out.println(i);
//	    			
//	    	 }
//     }
		
		//return statements
		
		int sum=add(10,20);
		System.out.println(sum);
	}
		public static int add(int a,int b)
		
		{
			int sum=(a+b);
			return sum;
		}
	
}
