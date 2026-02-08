package org.test;

public class Teacher extends Student{

	@Override
	public void percentage() {
		System.out.println(95);
		
	}
	public static void main(String[] args) {
		Teacher t=new Teacher();
		t.Student();
		t.regNo();
		t.mark();
		t.percentage();
	}

}
