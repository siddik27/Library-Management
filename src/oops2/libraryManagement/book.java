package oops2.libraryManagement;

public class book {
    private String title;
    private String author;
    private int price;

    //constructor
    public book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    //setter and getter


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString(){
        return "Title: "+title+" , "+"Author: "+author+" , "+"Price: "+price;
    }
}
