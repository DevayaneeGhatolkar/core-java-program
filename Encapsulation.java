package com.devayanee;

import java.util.Scanner;

public class Encapsulation {
	    private int bookId;
	    private String bookName;
	    private String authorName;

	    public void setBookId(int bookId) {
	        this.bookId = bookId;
	    }

	    public void setBookName(String bookName) {
	        this.bookName = bookName;
	    }

	    public void setAuthorName(String authorName) {
	        this.authorName = authorName;
	    }

	    public int getBookId() {
	        return bookId;
	    }

	    public String getBookName() {
	        return bookName;
	    }

	    public String getAuthorName() {
	        return authorName;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Encapsulation b = new  Encapsulation();

	        System.out.print("Enter Book ID: ");
	        b.setBookId(sc.nextInt());
	        sc.nextLine();

	        System.out.print("Enter Book Name: ");
	        b.setBookName(sc.nextLine());

	        System.out.print("Enter Author Name: ");
	        b.setAuthorName(sc.nextLine());

	        System.out.println("Book ID: " + b.getBookId());
	        System.out.println("Book Name: " + b.getBookName());
	        System.out.println("Author: " + b.getAuthorName());
	    }
}