package com.devayanee;

public class Students{
	    private int rollNo;
	    private String name;
	    private String course;

	    public void setRollNo(int rollNo) {
	        this.rollNo = rollNo;
	    }

	    public int getRollNo() {
	        return rollNo;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setCourse(String course) {
	        this.course = course;
	    }

	    public String getCourse() {
	        return course;
	    }

	    public static void main(String[] args) {
	        Students s = new Students();

	        s.setRollNo(1);
	        s.setName("Devayanee");
	        s.setCourse("Information Technology");

	        System.out.println("Roll No: " + s.getRollNo());
	        System.out.println("Name: " + s.getName());
	        System.out.println("Course: " + s.getCourse());
	    }
	}

