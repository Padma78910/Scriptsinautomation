package com.ControlFlowStatements;

public class decisionMakingStatementExamples {

	public static void main(String[] args) {
		int a=20;
		int b=10;
		int c=15;
		
		//if statement
//		if(a>b)
//		{
//			System.out.println("the value of a is greater than b");
//		}
//       
		//if-else statement
		
//		if (a>b) 
//		{
//			System.out.println("true");
//		}
//		else {
//			System.out.println("false");
//		}
		
		//if-else-if statement 
     	
//		if((a<b)&&(a<c))
//		{
//			System.out.println("the value of a is greate than b and c");
//		}
//		else
//			if(b<c) 
//			{
//				System.out.println("the value of b is greate than a and c");
//			}
//			else
//			{
//				System.out.println("the value of c is greate than a and c");
//			}
		
		
		
		//nested if statement
		
		//if statement inside of if statement block condition is called nested-if statement
		
//		if(a>b)
//		{
//			System.out.println("manual");
//			if(b<c)
//			{
//				System.out.println("automation");
//				System.out.println("testing");
//			}
//			System.out.println("java");
//		}
		
		
		
		//switch statement
		//break is used to stop the statement to execute for next statement
		int weekdays=7;
		switch(weekdays)
		{
		case 1:
			System.out.println("monday");
			break;
		case 2:
			System.out.println("tuesday");
			break;
		case 3:
			System.out.println("wednesday");
			break;
		case 4:
			System.out.println("thrusday");
			break;
		case 5:
			System.out.println("saturday");
			break;
		case 6:
			System.out.println("friday");
			break;
		case 7:
			System.out.println("sunday");
			break;
			default:
		}
		
	}
	
	
	

}
