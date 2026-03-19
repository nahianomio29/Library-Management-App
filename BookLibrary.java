// BookLibrary.java
// Library class to manage collection of books using arrays

import java.io.*;
import java.util.Scanner;

public class BookLibrary
{
    private Book[] bookList; // array to store all books
    private int count; // current number of books in library

    // constructor to initialize the book array
    public BookLibrary()
    {
        bookList = new Book[500]; // create array with capacity of 500 books
        count = 0; // start with 0 books
    }

    // method to add a book to the library
    public void addBook(Book book)
    {
        if (count >= bookList.length)
        {
            return; // check if array has space
        }
            bookList[count] = book; // add book at current position
            count++; // increment book count
    }

    // method to remove a book by ISBN
    public boolean removeBook(String isbn)
    {
        // loop through all books to find matching ISBN
        for (int i = 0; i < count; i++)
        {
            if (bookList[i].getIsbn().equals(isbn))
            {
                // shift all books after removed book one position left
                for (int j = i; j < count - 1; j++)
                {
                    bookList[j] = bookList[j + 1];
                }
                bookList[count - 1] = null; // clear last position
                count--; // decrement book count
                return true; // book removed successfully
            }
        }
        return false; // book not found
    }

    // method to search for a book by ISBN
    public Book searchByISBN(String isbn)
    {
        // loop through all books to find matching ISBN
        for (int i = 0; i < count; i++)
        {
            if (bookList[i].getIsbn().equals(isbn))
            {
                return bookList[i]; // return the found book
            }
        }
        return null; // book not found
    }

    // method to search for books by author
    public Book[] searchByAuthor(String author) {
        Book[] searchResult = new Book[count]; // create array to store books
        int bookFound = 0; // number of books found

        // loop to go through all books
        for (int i = 0; i < this.count; i++) {
            String authorName = bookList[i].getAuthor(); // get the author name of the book

            // check if author name matches
            if (authorName.equals(author)) {
                searchResult[bookFound] = bookList[i]; // if matches, add book to the array
                bookFound++; // increment count
            }
        }
        return searchResult;
    }


    // method to get all books in the library
    public Book[] listAllBooks()
    {
        Book[] result = new Book[count]; // create array with exact size
        // copy all books to result array
        for (int i = 0; i < count; i++)
        {
            result[i] = bookList[i];
        }
        return result; // return array of all books
    }

    // method to get the number of books
    public int getCount()
    {
        return count;
    }

    // method to load books from file
    public void loadBooksFromFile(String filename)
    {
        try
        {
            File file = new File(filename);

            if (!file.exists())
            {
                return;
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine())
            {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 3)
                {
                    addBook(new Book(data[0].trim(), data[1].trim(), data[2].trim()));
                }
            }

            scanner.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + filename);
        }
    }

    // method to save books to file
    public void saveBooksToFile(String filename)
    {
        try
        {
            PrintWriter writer = new PrintWriter(new File(filename)); // simple way to write to file

            // loop over all books currently stored
            for (int i = 0; i < count; i++)
            {
                Book book = bookList[i]; // get book at index

                // write book info as comma-separated line
                writer.println(book.getIsbn() + "," + book.getTitle() + "," + book.getAuthor());
            }

            writer.close(); // close writer when done
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error writing to file: " + e.getMessage()); // display write error
        }
    }


}