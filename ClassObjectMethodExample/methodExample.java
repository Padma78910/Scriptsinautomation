package com.ClassObjectMethodExample;

public class methodExample {
	int sid;
	String sname;
	String scourse;
    int sfee;	
//    public void methodname1() {
//    	System.out.println(sid);
//    	System.out.println(sname);
//    	System.out.println(scourse);
//    	System.out.println(sfee);
//    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.sid=101;
		s.sname="omaira";
		s.scourse="Testing tools";
		s.sfee=8000;
		s.methodname1();
		Student s2=new Student();
		s2.sid=102;
		s2.sname="chikky";
		s2.scourse="Automation";
		s2.sfee=10000;
		s2.methodname1();

	}
	 public void methodname1() {
	    	System.out.println(sid);
	    	System.out.println(sname);
	    	System.out.println(scourse);
	    	System.out.println(sfee);
	    }

}
