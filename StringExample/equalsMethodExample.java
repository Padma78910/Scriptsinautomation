package com.StringExample;

public class equalsMethodExample {

	public static void main(String[] args) {
		String s1="Livetech";
	      System.out.println(s1);
	      String s2="Livetech123@gmail.com";
	      System.out.println(s2);
	      System.out.println(s1+" "+s2);
	      String s3="hello";
	      String s4=new String("hello world");
	      String s5="hello";
	      String s6=new String("hello world");
	     

	      //==address will verify
	      // equals will verify text or data will verify
	      System.out.println(s3==s5);//true
	      System.out.println(s3==s4);//false
	      System.out.println(s3==s6);//false
	      System.out.println(s5==s6);//false
	      System.out.println(s4==s6);//false
	      
	      // equals() will verify text or data will verify
	      
	      System.out.println(s3.equals(s5));//true
	      System.out.println(s3.equals(s4));//false
	      System.out.println(s3.equals(s6));//false
	      System.out.println(s5.equals(s6));//false
	      System.out.println(s4.equals(s6));//true
	      

	}

}
