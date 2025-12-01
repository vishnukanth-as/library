
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();
        int choice;

        do {
            System.out.println("\n--- BOOK MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    dao.addBook(title, author, price);
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    dao.deleteBook(id);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
