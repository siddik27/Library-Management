package oops2.libraryManagement;

import java.util.ArrayList;

public class Library {
    private String libraryName;
    ArrayList<book> books = new ArrayList<>();

    //constructor
    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    //adding books
    public void addBook(book b){
        this.books.add(b);
    }

    //display all books
    public book displayAllBooks(){
        for (book b:books){
            if (!books.isEmpty()){
                System.out.println(b);
            }
        }
        return null;

    }

    //search book
    public book searchBook(String searchTitle){
      for(book b:books){
          if(b.getTitle().equalsIgnoreCase(searchTitle)){
              return b; //book found
          }

      }
        return null; //book not found

    }
    //for checking if arraylist is empty or not?
    public boolean isEmpty(){
        return books.isEmpty();
    }
}
