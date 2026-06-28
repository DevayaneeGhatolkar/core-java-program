package com.devayanee;

public class Student {
	Student(){
		System.out.println("Hello im student");
	}
	Student(String name){
				System.out.println("Hello:" + name);
			}
			Student(int age) {
			System.out.println("Age:" + age);			}
			public static void main(String[] args) 
			{
				Student obj1 = new Student();
				Student obj2 = new Student("Rahul");
				Student obj3 = new Student(22);
				
			}
}
