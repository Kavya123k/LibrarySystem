import java.util.*;

class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrowBook() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("✅ You borrowed: " + title);
        } else {
            System.out.println("❌ Book already borrowed!");
        }
    }

    public void returnBook() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("✅ You returned: " + title);
        } else {
            System.out.println("❌ This book was not borrowed!");
        }
    }

    public void displayBook() {
        System.out.println("📖 " + title + " by " + author + (isBorrowed ? " (Borrowed)" : " (Available)"));
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> library = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Library Management Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    library.add(new Book(title, author));
                    System.out.println("✅ Book added successfully!");
                    break;

                case 2:
                    if (library.isEmpty()) {
                        System.out.println("📌 No books in the library!");
                    } else {
                        System.out.println("\n📚 Library Books:");
                        for (Book b : library) {
                            b.displayBook();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book Title to Borrow: ");
                    String borrowTitle = sc.nextLine();
                    boolean foundBorrow = false;
                    for (Book b : library) {
                        if (b.getTitle().equalsIgnoreCase(borrowTitle)) {
                            b.borrowBook();
                            foundBorrow = true;
                            break;
                        }
                    }
                    if (!foundBorrow) {
                        System.out.println("❌ Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book Title to Return: ");
                    String returnTitle = sc.nextLine();
                    boolean foundReturn = false;
                    for (Book b : library) {
                        if (b.getTitle().equalsIgnoreCase(returnTitle)) {
                            b.returnBook();
                            foundReturn = true;
                            break;
                        }
                    }
                    if (!foundReturn) {
                        System.out.println("❌ Book not found!");
                    }
                    break;

                case 5:
                    System.out.println("👋 Exiting Library System. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
