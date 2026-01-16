package com.fourloop.app;

public class Book {
    String author;
    String title;
    int numberOfCopies;


    public Book(String title, String author, int numberOfCopies) {
        this.author = author;
        this.title = title;
        this.numberOfCopies = numberOfCopies;
    }

    public String getBookString(boolean withCopies) {
        if (withCopies == true) {
            return String.format("%s, %s ( %d copies available)", title, author, numberOfCopies);
        }
        else {
            return String.format("%s, %s", title, author);

        }
    }

    public void displayBook(){
        System.out.println(this.getBookString(true));
    }

}
