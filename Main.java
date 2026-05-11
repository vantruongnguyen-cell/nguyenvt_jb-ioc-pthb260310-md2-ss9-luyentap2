package LuyenTap2;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo 3 đối tượng Book
        Book book1 = new Book("Java", "James", 100.0);
        Book book2 = new Book("Python", "Guido", 120.0);
        Book book3 = new Book("C++", "Bjarne", 150.0);

        // Lưu trữ vào mảng Book[]
        Book[] bookList = {book1, book2, book3};

        // In tiêu đề
        System.out.println("----- LIST OF BOOKS -----");

        // Duyệt mảng và gọi phương thức printInfo()
        for (Book b : bookList) {
            b.printInfo();
        }
    }
}
