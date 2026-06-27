import java.util.Scanner;

public class LibraryManager {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Books bookController = new Books();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Search Book");
            System.out.println("6. Add Book");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    bookController.showBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int issueId = scanner.nextInt();
                    scanner.nextLine();
                    bookController.giveBook(issueId);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int returnId = scanner.nextInt();
                    scanner.nextLine();
                    bookController.returnBook(returnId);
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    int removeId = scanner.nextInt();
                    scanner.nextLine();
                    bookController.removeBook(removeId);
                    break;

                case 5:
                    System.out.print("Enter Book Name: ");
                    String name = scanner.nextLine();
                    bookController.searchBook(name);
                    break;

                case 6:
                    System.out.print("Enter Book Name: ");
                    String bookName = scanner.nextLine();

                    System.out.print("Enter Author Name: ");
                    String authorName = scanner.nextLine();

                    bookController.addBook(bookName, authorName, true);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        scanner.close();
    }
}