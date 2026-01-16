package com.fourloop.app;

public class Library {
    Book[] booksArray = {};
    Member[] membersArray = {};

    public Library(Book[] booksArray, Member[] membersArray) {
       this.booksArray = booksArray;
       this.membersArray = membersArray;
    }

    public void displayListBooks() {
        for(int i = 0; i < booksArray.length; i++) {
            booksArray[i].displayBook();
        }
    }

    public void displayListMembers() {
        for(int i = 0; i < membersArray.length; i++) {
            membersArray[i].displayMember();
        }
    }

    public void displayListBooksWithNumerotation() {
        for(int i = 0; i < booksArray.length; i++) {
          String bookListWithNum = String.format("%d. %s", i + 1, booksArray[i].getBookString(true));
          System.out.println(bookListWithNum);
        }
    }

    public void displayListMembersWithNumerotation() {
        for(int i = 0; i < membersArray.length; i++) {
            String memberListWithNum = String.format("%d. %s", i + 1, membersArray[i].getMemberString());
            System.out.println(memberListWithNum);
        }
    }

    public Book selectBook(int scanner){
        int index = scanner - 1;
        return booksArray[index];
    }
}
