package com.ClassObjectMethodExample;

public class Student {
	int sid;
	String sname;
	String scourse;
    int sfee;	
    public void methodname1() {
    	System.out.println(sid);
    	System.out.println(sname);
    	System.out.println(scourse);
    	System.out.println(sfee);
    }
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.sid=101;
		s.sname="omaira";
		s.scourse="Testing tools";
		s.sfee=8000;
		s.methodname1();

	}

}
