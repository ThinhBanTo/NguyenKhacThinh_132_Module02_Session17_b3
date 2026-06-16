package Session17.b3;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private double price;

    public Book(int id, String title, String author, int publishedYear, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    public Book(String title, String author, int publishedYear, double price) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublishedYear() { return publishedYear; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("ID: %d | Tiêu đề: %s | Tác giả: %s | Năm XB: %d | Giá: %.2f",
                id, title, author, publishedYear, price);
    }
}