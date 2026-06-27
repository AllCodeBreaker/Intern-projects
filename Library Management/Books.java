import java.util.ArrayList;

class Book {
    private int id;
    private String bname;
    private String bauthor;
    private boolean isAvailable;

    public Book(int id, String bname, String bauthor, boolean isAvailable) {
        this.id = id;
        this.bname = bname;
        this.bauthor = bauthor;
        this.isAvailable = isAvailable;
    }

    public int getId() {
        return id;
    }

    public String getBookName() {
        return bname;
    }

    public String getBookAuthor() {
        return bauthor;
    }

    public String getStatus() {
        return isAvailable ? "Available" : "Not Available";
    }

    public String getBook() {
        return bname + "\t" + bauthor + "\t" + getStatus();
    }

    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book is not available.");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Book is already available.");
        }
    }
}

public class Books {

    private ArrayList<Book> listOfBooks;
    private int nextId;

    public Books() {
        listOfBooks = new ArrayList<>();
        uploadDefaultBooks();
        nextId = 6;
    }

    private void uploadDefaultBooks() {
        listOfBooks.add(new Book(1, "Java Basics", "James", true));
        listOfBooks.add(new Book(2, "Introduction to Linux Kernel", "Linus Torvalds", true));
        listOfBooks.add(new Book(3, "Docker - Build your own container", "Prison", false));
        listOfBooks.add(new Book(4, "Software Architectures for Beginners", "Kumar Dong", true));
        listOfBooks.add(new Book(5, "System Design Complete Guide", "Allwin", false));
    }

    public void showBooks() {
        System.out.println("ID\tBook Name\t\t\tAuthor\t\t\tStatus");

        for (Book book : listOfBooks) {
            System.out.println(
                    book.getId() + "\t" +
                    book.getBookName() + "\t\t" +
                    book.getBookAuthor() + "\t\t" +
                    book.getStatus());
        }
    }

    public void addBook(String bname, String bauthor, boolean isAvailable) {
        listOfBooks.add(new Book(nextId++, bname, bauthor, isAvailable));
        System.out.println("Book added successfully!");
    }

    public void removeBook(int id) {

        for (Book book : listOfBooks) {
            if (book.getId() == id) {
                listOfBooks.remove(book);
                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void giveBook(int id) {

        for (Book book : listOfBooks) {
            if (book.getId() == id) {
                book.issueBook();
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void returnBook(int id) {

        for (Book book : listOfBooks) {
            if (book.getId() == id) {
                book.returnBook();
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public void searchBook(String name) {

        for (Book book : listOfBooks) {

            if (book.getBookName().equalsIgnoreCase(name)) {
                System.out.println("BOOK FOUND!");
                System.out.println("ID: " + book.getId());
                System.out.println("Name: " + book.getBookName());
                System.out.println("Author: " + book.getBookAuthor());
                System.out.println("Status: " + book.getStatus());
                return;
            }
        }

        System.out.println("Book not found.");
    }
}