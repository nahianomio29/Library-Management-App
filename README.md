# Library Management Application

## Description
A JavaFX desktop GUI application that allows users to manage a personal book library.
Built using object-oriented programming with a clean interface for adding, removing,
searching, and displaying books stored in an external file.

## Features
- Add and remove books by ISBN
- Search books by ISBN or Author name
- Display book cover images by ISBN
- List all books currently in the library
- Persistent storage — loads and saves library data to external .txt files
- Clean JavaFX GUI with organized button layout and output area

## Technologies Used
- Java
- JavaFX (GUI framework)
- File I/O (Scanner, PrintWriter)
- Object-Oriented Programming (classes, encapsulation, arrays)

## How to Run
1. Make sure Java and JavaFX are installed
2. Compile all .java files:
   javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml *.java
3. Run the application:
   java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml LibraryApp
4. Place book images in an `images/` folder named as `[ISBN].jpg` for image display

## Files
- `LibraryApp.java` — Main JavaFX application and UI
- `BookLibrary.java` — Library management logic (add, remove, search, file I/O)
- `Book.java` — Book model class with ISBN, title, and author fields
- `library_data.txt` — Sample data file (comma-separated: ISBN,Title,Author)

## Concepts Used
- JavaFX GUI development
- Object-Oriented Programming
- File I/O (load/save to .txt)
- Array-based data management
- Event-driven programming
