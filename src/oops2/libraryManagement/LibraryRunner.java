package oops2.libraryManagement;

import java.util.Scanner;

public class LibraryRunner {
    public static void main(String[] args) {
//        Library l1 = new Library("indian Library");
//        l1.addBook(new book("java basics","james gosling",500));
//        l1.addBook(new book("c++ basics","unknown",400));
//
//        l1.displayAllBooks();
//        l1.searchBook(" basics");

        //menu
        Scanner sc = new Scanner(System.in);
        Library library = null; //declaring library class
        while (true) {
            System.out.println("-----LIBRARY MANAGEMENT-----");
            System.out.println("1.Add Library");
            System.out.println("2.Add Book");
            System.out.println("3.Display all Books");
            System.out.println("4.Search a book");
            System.out.println("5.Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter Library name: ");
                    String name = sc.nextLine();
                    library = new Library(name);
                    System.out.println("Library created successfully");
                    break;
                case 2:
                    if(library==null){
                        System.out.println("Please create a library first");
                        break;
                    }
                    System.out.println("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.println("Enter Author name: ");
                    String author = sc.nextLine();
                    System.out.println("Enter price: ");
                    int price = sc.nextInt();
                    library.addBook(new book(title,author,price));
                    System.out.println("Book Added successfully");
                    break;
                case 3:
                    if(library==null){
                        System.out.println("Please create a library first");
                        break;
                    }
                    if(library.isEmpty()){
                        System.out.println("Please add a book");
                        break;
                    }
                    library.displayAllBooks();
                    break;
                case 4:
                    if(library==null){
                        System.out.println("Please create a library first");
                        break;
                    }
                    if(library.isEmpty()){
                        System.out.println("Please add a book");
                        break;
                    }
                    System.out.println("Enter Search Title: ");
                    String searchTitle = sc.nextLine();

                    book foundBook = library.searchBook(searchTitle);

                    if(foundBook==null){
                        System.out.println("Book not found !");
                    }
                    else {
                        System.out.println("Book found !");
                        System.out.println(foundBook);
                    }

                    break;
                case 5:
                    System.out.println("Thank you! Exiting......");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
