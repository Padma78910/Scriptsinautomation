package com.StringExample;

public class StringExamples {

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
      
      //equalsIgnore cases()
      String s7="hello";
      String s8="hello WORLD";
      System.out.println(s7.equals(s8));
      System.out.println(s7.equalsIgnoreCase(s8));
      
      //contains()
      System.out.println(s7.contains("o"));
      System.out.println(s8.contains("h"));
      System.out.println(s7.contains("h"));
      System.out.println(s8.contains("e"));
      
      
      //startsWith()
      System.out.println(s7.startsWith("o"));
      System.out.println(s8.startsWith("h"));
      System.out.println(s7.startsWith("h"));
      System.out.println(s8.startsWith("e"));
      
      
      //endsWith()
      System.out.println(s7.endsWith("o"));
      System.out.println(s8.endsWith("h"));
      System.out.println(s7.endsWith("h"));
      System.out.println(s8.endsWith("e"));
      
      
      //length()
      System.out.println(s7.length());
      System.out.println(s3.length());
      System.out.println(s8.length());
      
      
      //trim()
      
      String s9="   hello world   ";
      System.out.println(s9.length());
      System.out.println(s9.trim());
      System.out.println(s9.trim().length());
      
      //indexOf() and lastIndexOf()
      System.out.println(s9.indexOf("l"));
      System.out.println(s9.lastIndexOf("l"));
      
      
      //toLowerCase() and toUpperCase()
      String s10="HELLOWORLD";
      String s11="omaira";
      System.out.println(s10.toLowerCase());
      System.out.println(s9.toUpperCase());
      System.out.println(s11.toUpperCase());
      
      
      //charAt()
      System.out.println(s10.charAt(6));
      System.out.println(s11.charAt(3));
      System.out.println(s1.charAt(6));
      
      //subString()
      System.out.println(s1.substring(4));
      System.out.println(s1.substring(1,4));
      
      
      //replace() and replaceAll()
      System.out.println(s10.replace("HELLOWORLD","OMAIRACHIK"));
      System.out.println(s10.replaceAll("HELLOWORLD","chikky is the daughter of venky"));
      System.out.println(s11.replaceAll("omaira","venkystylish"));
	}

}
