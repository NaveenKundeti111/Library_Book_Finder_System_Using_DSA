import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }
}

public class LibrarySystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book by ID (Binary Search)");
            System.out.println("3. Search Book by Title (Linear Search)");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display All Books");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> addBook();
                case 2 -> searchById();
                case 3 -> searchByTitle();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> displayBooks();
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // 1️⃣ Add Book
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        // Sort by ID for Binary Search
        books.sort(Comparator.comparingInt(b -> b.id));

        System.out.println("Book added successfully!");
    }

    // 2️⃣ Binary Search by ID
    static void searchById() {
        System.out.print("Enter Book ID: ");
        int target = sc.nextInt();

        int start = 0;
        int end = books.size() - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (books.get(mid).id == target) {
                displayBook(books.get(mid));
                return;
            } else if (target < books.get(mid).id) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        System.out.println("Book not found!");
    }

    // 3️⃣ Linear Search by Title
    static void searchByTitle() {
        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                displayBook(b);
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // 4️⃣ Issue Book
    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (b.available) {
                    b.available = false;
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued!");
                }
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // 5️⃣ Return Book
    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                b.available = true;
                System.out.println("Book returned successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // 6️⃣ Display All Books
    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            displayBook(b);
        }
    }

    static void displayBook(Book b) {
        System.out.println("\nID: " + b.id);
        System.out.println("Title: " + b.title);
        System.out.println("Author: " + b.author);
        System.out.println("Available: " + (b.available ? "Yes" : "No"));
    }
}