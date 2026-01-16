package com.fourloop.app;

import java.util.Scanner;

public class App {

        public static String loanABook(String book, String member) {
            return String.format("Book %s loaned to %s", book, member);
        }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int selected = 1;
        while (selected != 0) {
        System.out.println("""
                === Library System ===
                1. List books
                2. List members
                3. Loan book
                0. Exit
                Choice:
                """);

        selected = scanner.nextInt();

            Book myBook1 = new Book("La vie devant soi", "Romain Gary", 3);
            Book myBook2 = new Book("1984", "George Orwell", 2);
            Book myBook3 = new Book("La promesse de l'aube",  "Romain Gary", 2);
            Book myChosenBook = new Book("blo",  "blo", 2);

            Member myMember1 = new Member("Seigneur","Bémol");
            Member myMember2 = new Member("Jean","Trou");
            Member myChosenMember = new Member("blo","blo");
            Book[] allBooks = {myBook1, myBook2, myBook3};
            Member[] allMembers = {myMember1, myMember2};
            Library myLibrary = new Library(allBooks, allMembers);


        if ( selected == 1) {
            myLibrary.displayListBooks();
        }
        else if (selected == 2) {
            myLibrary.displayListMembers();
        }
        else if (selected == 3) {

            System.out.println("Choose a book:");
            myLibrary.displayListMembersWithNumerotation();
            myLibrary.displayListBooksWithNumerotation();

            System.out.println("Choice:");
            int  chosenBookInput = scanner.nextInt();
            Book myChosen = myLibrary.selectBook(chosenBookInput);

            System.out.println("Choose a member:");
            myLibrary.displayListMembersWithNumerotation();
            myLibrary.displayListMembers();

            System.out.println("Choice:");
            int chosenMember = scanner.nextInt();
            if (chosenMember == 1){
                myChosenMember = myMember1;
            }
            else if (chosenMember ==2) {
                myChosenMember = myMember2;
            }
            System.out.println(loanABook(myChosen.getBookString(false), myChosenMember.getMemberString()));
       }
        else if (selected == 0) {
            System.out.println("Goodbye");
        }
        else {
            System.out.println("Invalid choice.");
        }

        }
    }
}
