package practice;

class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void printInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Price: " + this.price);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Java", "James", 100.0);
        Book b2 = new Book("Python", "Guido", 120.0);
        Book b3 = new Book("C++", "Bjarne", 150.0);

        Book[] bookList = {b1, b2, b3};

        System.out.println("----- LIST OF BOOKS -----");
        
        for (Book b : bookList) {
            b.printInfo();
        }
    }
}