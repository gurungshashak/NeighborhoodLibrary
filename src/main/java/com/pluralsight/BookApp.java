package com.pluralsight;

import java.util.Scanner;

public class BookApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Book [] list = {new Book(1, "To Kill a Mockingbird", "9780061120084"),
        new Book(2, "The Great Gatsby", "9780743273565"),
        new Book(3, "Pride and Prejudice", "9780141439518"),
        new Book(4, "Moby-Dick", "9781503280786"),
        new Book(5, "The Catcher in the Rye", "9780316769488"),
        new Book(6, "Jane Eyre", "9780142437209"),
        new Book(7, "Brave New World", "9780060850524"),
        new Book(8, "The Hobbit", "9780547928227"),
        new Book(9, "Fahrenheit 451", "Fahrenheit 451"),
        new Book(10, "1984", "9780451524935"),
        new Book(11, "Crime and Punishment", "9780140449136"),
        new Book(12, "Wuthering Heights", "9780141439556"),
        new Book(13, "The Lord of the Rings", "9780544003415"),
        new Book(14, "The Alchemist", "9780062315007"),
        new Book(15, "The Book Thief", "9780375842207"),
        new Book(16, "The Road", "9780307387899"),
        new Book(17, "A Game of Thrones", "9780553593716"),
        new Book(18, "The Kite Runner", "9781594631931"),
        new Book(19, "The Fault in Our Stars", "9780525478812")
        };

        while(true){
            System.out.println("\n==Welcome to the Library Book App==\n");
            System.out.println("1.Show Available Books");
            System.out.println("2.Show Checked Out Books");
            System.out.println("3.Exit- close out of the Application");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            switch(choice){
                case 1:
                    allBookList(list);

                    break;
                case 2:
                    System.out.println("\nChecked Out Books\n");
                    break;
                case 3:
                    System.out.println("\nThanks for using our library");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    public static void allBookList(Book[] books){
        Scanner input = new Scanner(System.in);

        for(Book book : books)
            System.out.println("Id: " + book.getId() + " " + "Title: " + book.getTitle() + " " + "ISBN: " + book.getIsbn());

        System.out.println("Enter Book ID: ");
        int id = input.nextInt();

    }

}



