package managementSystem;

import java.util.Arrays;

public class Student {
    protected String name;
    protected int rollno;
   protected double marks[];
    
    
    Student(String name,int rollno,double marks[]){
    	this.name=name;
    	this.rollno=rollno;
    	this.marks=marks;
    }


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getRollno() {
		return rollno;
	}


	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public double[] getMarks() {
		return marks;
	}


	public void setMarks(double[] marks) {
		this.marks = marks;
	}


	public void display() {
		System.out.println("Name of student is :" +getName());
		System.out.println("Roll No of Student is :"+getRollno());
		System.out.println("Marks of students is :" +Arrays.toString(marks));
	}
    
}
