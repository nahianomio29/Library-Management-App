// Book.java

public class Book
{
    private String isbn;   // book ISBN
    private String title;  // book title
    private String author; // book author

    // constructor
    public Book(String ISBN, String title, String author)
    {
        this.isbn = ISBN;
        this.title = title;
        this.author = author;
    }

    // getter method for ISBN
    public String getIsbn()
    {
        return isbn;
    }
    // getter method for title
    public String getTitle()
    {
        return title;
    }
    // getter method for author
    public String getAuthor()
    {
        return author;
    }

    // return CSV line for saving
    public String toCsvLine()
    {
        return (isbn + "," + title + "," + author);
    }

    // readable string for display
    @Override public String toString()
    {
        return ("ISBN: " + isbn + ", Title: " + title + ", Author: " + author);
    }
}
