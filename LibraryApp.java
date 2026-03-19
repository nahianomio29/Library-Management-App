import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.File;

public class LibraryApp extends Application
{
    private BookLibrary bookLibrary; // book library object
    private TextField isbnInput, titleInput, authorInput; // input fields for isbn, title, and author name
    private TextArea output; // output area
    private ImageView image; // image view area

    @Override public void start(Stage stage)
    {
        bookLibrary = new BookLibrary(); // create bookLibrary object
        bookLibrary.loadBooksFromFile("library_data.txt"); // load data from file

        // create input fields
        isbnInput = new TextField(); // create isbn input field
        isbnInput.setPrefWidth(250); // set size
        HBox isbnInputBox = new HBox(230, new Label("ISBN:"), isbnInput); // align label and isbn input box horizontally

        titleInput = new TextField(); // create title input field
        titleInput.setPrefWidth(250); // set size
        HBox titleInputBox = new HBox(233, new Label("Title:"), titleInput); // align label and title input box horizontally

        authorInput = new TextField(); // create author input field
        authorInput.setPrefWidth(250); // set size
        HBox authorInputBox = new HBox(220, new Label("Author:"), authorInput); // align label and author input box horizontally

        // vbox to align the three input fields vertically
        VBox inputLayout = new VBox(10, isbnInputBox, titleInputBox, authorInputBox);

        // create buttons
        // add button
        Button addButton = new Button("Add Book"); // create button to add books to library
        addButton.setPrefWidth(250); // set button size

        // set action for add button
        addButton.setOnAction(e ->
        {
            String isbn = isbnInput.getText().trim(); // read isbn
            String title = titleInput.getText().trim(); // read title
            String author = authorInput.getText().trim(); // read author name

            // need to input all field
            if (isbn.isEmpty() || title.isEmpty() || author.isEmpty())
            {
                output.setText("Required all field input.");
                return;
            }
            // otherwise add the book
            else
            {
                Book book = new Book(isbn, title, author); // call bookList class toString method
                bookLibrary.addBook(book); // add the book
                output.setText("Book added successfully!\n" + book); // show isbn, title and author name of the new book
            }
            // clear input fields once added
            isbnInput.clear();
            titleInput.clear();
            authorInput.clear();
        });

        // remove button
        Button removeButton = new Button("Remove Book"); // create button to remove books from library
        removeButton.setPrefWidth(250); // set button size

        // set action for remove button
        removeButton.setOnAction(e ->
                {
                    String isbn = isbnInput.getText().trim(); // read isbn

                    // if field is empty, do nothing
                    if (isbn.isEmpty())
                    {
                        output.setText("Enter ISBN.");
                        return;
                    }

                    // if isbn exist in the file, remove
                    if (bookLibrary.removeBook(isbn)) // call bookLibrary class remove book method
                    {
                        output.setText("Book removed successfully!");
                    }
                    // if isbn does not exist in file, show error
                    else
                    {
                        output.setText("Book not found. Please check the ISBN.");
                    }

                    isbnInput.clear(); // clear isbn input field once removed
                });

        // search by isbn button
        Button searchByISBNButton = new Button("Search Book by ISBN"); // create button to search book using isbn
        searchByISBNButton.setPrefWidth(250); // set button size

        // set action button for search by isbn
        searchByISBNButton.setOnAction(e ->
        {
            String isbn = isbnInput.getText().trim(); // read isbn input

            // if input field empty, show error
            if (isbn.isEmpty())
            {
                output.setText("Enter ISBN");
                return;
            }
            Book book = bookLibrary.searchByISBN(isbn); // call bookLibrary class search by isbn method
            if (book != null)
            {
                // if book found, display
                output.setText("Book found: " + book);
            }
            else
            {
                // otherwise shoe error
                output.setText("Book not found.");
            }
        });

        // search by author button
        Button searchByAuthorButton = new Button("Search Books by Author"); // create button to search books by author
        searchByAuthorButton.setPrefWidth(250); // set button size

        // set action for search by author button
        searchByAuthorButton.setOnAction(e ->
        {
            String author = authorInput.getText().trim(); // read author input

            // if input field empty, show error
            if (author.isEmpty())
            {
                output.setText("Enter author name.");
                return;
            }

            Book[] books = bookLibrary.searchByAuthor(author); // call bookLibrary class search by author method

            // if list empty, show nothing
            if (books.length == 0)
            {
                output.setText("No books found.");
                return;
            }
            // display books
            StringBuilder stringBuilder = new StringBuilder();
            // go through each book in the list
            for (Book book : books)
            {
                stringBuilder.append(book).append("\n");
            }
            output.setText(stringBuilder.toString()); // display output
        });

        // display image button
        Button displayImageButton = new Button("Display Book Image by ISBN"); // create button to display book image
        displayImageButton.setPrefWidth(250); // set button size

        // set action for display image button
        displayImageButton.setOnAction(e ->
        {
            String isbn = isbnInput.getText().trim(); // read isbn input

            // if input is empty, show error
            if (isbn.isEmpty())
            {
                output.setText("Enter ISBN.");
                return;
            }

            File file = new File("images/" + isbn + ".jpg"); // file path for images

            // if file exists, show
            if (file.exists())
            {
                image.setImage(new Image(file.toURI().toString()));
                output.setText("Displaying image for " + isbn);
            }
            else
            {
                // otherwise show nothing
                image.setImage(null);
                output.setText("Image not found.");
            }
        });

        // list all books button
        Button listAllButton = new Button("List All Books"); // create button to show all books
        listAllButton.setPrefWidth(250); // set button size

        // set action for list all button
        listAllButton.setOnAction(e ->
        {
            Book[] books = bookLibrary.listAllBooks(); // call bookLibrary listAllBooks method

            // if list is empty, show error
            if (books.length == 0)
            {
                output.setText("Library is empty.");
                return;
            }

            // display all books in file
            StringBuilder stringBuilder = new StringBuilder("All Books:\n");
            // loop to go through each book
            for (Book book : books)
            {
                stringBuilder.append(book).append("\n");
            }
            output.setText(stringBuilder.toString()); // display calling toString from BookList class
        });

        // save button
        Button saveButton = new Button("Save Books"); // create button to save books to external file
        saveButton.setPrefWidth(250); // set button size

        // set action for save button
        saveButton.setOnAction(e ->
        {
            String file = "books.txt"; // create file called books.txt
            bookLibrary.saveBooksToFile(file); // call bookLibrary save book method
            output.setText("Books saved to " + file + " successfully."); // display message
        });

        // exit button
        Button exitButton = new Button("Exit"); // create button to exit the application
        exitButton.setPrefWidth(250); // set button size

        // set action for exit button
        exitButton.setOnAction(e ->
        {
            output.setText("Application exited successfully.");
            stage.close();
        });

        HBox addButtonRemoveButton = new HBox(10, addButton, removeButton); // hbox to set add button and remove button in a row
        HBox searchButtons = new HBox(10, searchByISBNButton, searchByAuthorButton); // hbox to set search by isbn and search by author button in a row
        HBox displayAllButtons = new HBox(10, displayImageButton, listAllButton); // hbox to set display image button and list all button in a row
        HBox saveAndExitButtons = new HBox(10, saveButton, exitButton); // hbox to set save button and exit button in a row

        // vbox to align 4 rows of buttons
        VBox buttonLayout = new VBox(10, addButtonRemoveButton, searchButtons, displayAllButtons, saveAndExitButtons);

        // create output area
        output = new TextArea();
        output.setText("Loaded books from library_data.txt");
        output.setEditable(false); // disable access to edit
        VBox outputAreaVBox = new VBox(10, new Label("Output:"), output); // create label and align vertically

        // create book image view area
        image = new ImageView();
        image.setPreserveRatio(true);

        // set up main layout
        VBox appLayout = new VBox(10, inputLayout, buttonLayout, outputAreaVBox, image); // vbox to align everything vertically
        appLayout.setPadding(new Insets(10)); // set padding around the whole layout

        // set scene and stage
        stage.setScene(new Scene(appLayout, 600, 800));
        stage.setTitle("Library Application");
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}