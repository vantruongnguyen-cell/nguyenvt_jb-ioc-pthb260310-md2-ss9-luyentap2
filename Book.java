package LuyenTap2;

public class Book {
    // 1. Các thuộc tính private (Tính đóng gói)
    private String title;
    private String author;
    private double price;

    // 2. Constructor (Khuyến khích)
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // 3. Phương thức in thông tin
    public void printInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Author: " + this.author);
        System.out.println("Price: " + this.price);
        System.out.println(); // Dòng trống để ngăn cách các cuốn sách
    }
}