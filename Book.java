public class Book {

    private int bookId;
    private String bookName;
    private String author;
    private int availableCopies;

    // Default constructor
    Book() {

    }

    // Parameterized constructor
    Book(int id, String name, String author, int copies) {

        this.bookId = id;
        this.bookName = name;
        this.author = author;
        this.availableCopies = copies;
    }

    // Getters and Setters

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
}