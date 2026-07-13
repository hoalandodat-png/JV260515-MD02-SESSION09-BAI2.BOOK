package session09;

public class Book {

    // Thuộc tính private
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book(String title, String author, double price) {
        this.title  = title;
        this.author = author;
        this.price  = price;
    }

    // Getter / Setter
    public String getTitle()             { return title; }
    public void   setTitle(String title) { this.title = title; }

    public String getAuthor()              { return author; }
    public void   setAuthor(String author) { this.author = author; }

    public double getPrice()             { return price; }
    public void   setPrice(double price) { this.price = price; }

    // In thông tin sách
    public void printInfo() {
        System.out.println("Title: "  + title);
        System.out.println("Author: " + author);
        System.out.println("Price: "  + price);
    }
    public static void main(String[] args) {

        // Tạo 3 đối tượng Book
        Book[] books = {
                new Book("Java",   "James",  100.0),
                new Book("Python", "Guido",  120.0),
                new Book("C++",    "Bjarne", 150.0)
        };

        // In danh sách sách
        System.out.println("----- LIST OF BOOKS -----");
        for (Book book : books) {
            System.out.println();
            book.printInfo();
        }
    }
}