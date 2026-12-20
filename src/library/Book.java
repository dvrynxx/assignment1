package library;

public class Book {
    private String title;
    private String author;
    private int pages;
    private double price;
    private boolean available;
    private static int totalBooks = 0;

    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.pages = 1;
        this.price = 0;
        this.available = true;
        totalBooks++;
    }

    public Book(String title, String author, int pages, double price, boolean available) {
        setTitle(title);
        setAuthor(author);
        setPages(pages);
        setPrice(price);
        this.available = available;
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Pages must be more than 0. Value not changed.");
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative. Value not changed.");
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getInfo() {
        String status;
        if (available) {
            status = "available";
        } else {
            status = "borrowed";
        }
        return title + " by " + author + ", " + pages + " pages, " + price + "$, " + status;
    }

    public boolean borrowBook() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    public void returnBook() {
        available = true;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}
