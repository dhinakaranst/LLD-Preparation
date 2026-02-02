import java.util.*;

class Book {
    String title;
    String author;
    String genre;
    boolean isAvailable;

    Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
    }

}

class Member{
    String username;
    List<Book> borrowedBooks;

    Member(String username){
        this.username = username;
        this.borrowedBooks = new ArrayList<>();
    }

    boolean borrowedBook(Book book){
        if(borrowedBooks.size() < 5 && book.isAvailable){
            borrowedBooks.add(book);
            book.isAvailable = false;
            return true;
        }
        return false;
    }

    void returnBook(Book book){
        borrowedBooks.remove(book);
        book.isAvailable = true;
    }
}

public class LibraryManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Book> books = new ArrayList<>();
    static List<Member> members = new ArrayList<>();

    static Member loggedInMember = null;
    static final String adminUsername = "admin";
    static final String adminPassword = "password";

    public static void main(String[] args) {
        books.add(new Book("Science","john","Educational"));
        books.add(new Book("Social","jane","Educational"));

        while(true){
            System.out.print("Enter role (admin/user: ");
            String role = sc.nextLine();

            if(role.equals("admin")){
                loginAsAdmin();
            }else if(role.equals("user")){
                loginAsUser();
            }
            else{
                System.out.println("Invalid role. Please try again.");
            }
        }

    }

    private static void loginAsAdmin(){
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if(username.equals(adminUsername) && password.equals(adminPassword)){
            System.out.println("Logged in as admin.");
            adminMenu();
        }
        else{
            System.out.println("invalid admin credentials.");
        }
    }

    private static void loginAsUser(){
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        loggedInMember = findOrCreateMember(username);
        System.out.println("Logged in as user.");
        userMenu();
    }

    private static Member findOrCreateMember(String username){
        for(Member member : members){
            if(member.username.equals(username)){
                return member;
            }
        }
        Member newMember = new Member(username);
        members.add(newMember);
        return newMember;
    }

    private static void userMenu(){
        while(true){
            System.out.println("\nLibrary Management System");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Display All Members");
            System.out.println("5. Exit");


            System.out.print("Enter Your Choice: ");
            int choice  = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1: borrowBook(); break;
                case 2: returnBook(); break;
                case 3: displayAllBooks(); break;
                case 4: displayAllMembers(); break;
                case 5: return;
                default: System.out.println("Invalid Choice. Please try again.");

            }
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Add Member");
            System.out.println("5. Display All Books");
            System.out.println("6. Display All Members");
            System.out.println("7. Exit");

            System.out.println("Enter your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    updateBook();
                    break;
                case 3:
                    removeBook();
                    break;
                case 4:
                    addMember();
                    break;
                case 5:
                    displayAllBooks();
                    break;
                case 6:
                    displayAllMembers();
                    break;
                case 7:
                    return;
                default:
                    System.out.println(("Invalid Choice. Please try again."));
            }
        }

    }

    private static void addBook(){
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter the book author: ");
        String author = sc.nextLine();
        System.out.print("Enter book genre: ");
        String genre = sc.nextLine();
        books.add(new Book(title,author,genre));
        System.out.println("Book added Successfully.");
    }

    private static void updateBook(){
        System.out.print("Enter Book Title to Update: ");
        String title = sc.nextLine();

        Book book = findBookByTitle(title);
        if(book != null){
            System.out.print("Enter new author: ");
            book.author = sc.nextLine();
            System.out.print("Enter new genre: ");
            book.genre = sc.nextLine();
            System.out.println("Book Updated Successfully.");
        }
        else{
            System.out.println("Book not found");
        }
    }

    private static void removeBook(){
        System.out.print("Enter the title to remove");
        String title  = sc.nextLine();

        Book book = findBookByTitle(title);
        if(book != null){
            books.remove(book);
            System.out.println("Book removed successfully.");
        }
        else{
            System.out.println("Book not found.");
        }
    }

    private static void addMember(){
        System.out.print("Enter member username: ");
        String username = sc.nextLine();
        members.add(new Member(username));
        System.out.println("Member added successfully.");
    }

    private static void displayAllBooks(){
        if(books.isEmpty()){
            System.out.println("No Books available");
        }
        else{
            System.out.println("\nList of Books:");
            for(Book book: books){
                System.out.println("Title: "+ book.title + ", Author: "+ book.author + ", genre: "+ book.genre);
            }
        }
    }

    private static void displayAllMembers(){
        if(members.isEmpty()){
            System.out.println("No members exist");
        }
        else{
            System.out.println("\nList if Members:");
            for(Member member : members){
                System.out.println("Username: "+ member.username + ", Borrowed Books: "+ member.borrowedBooks.size());
            }
        }
    }

    private static Book findBookByTitle(String title){
        for(Book book: books){
            if(book.title.equalsIgnoreCase(title)){
                return book;
            }
        }
        return null;
    }

    private static void borrowBook(){
        System.out.print("Enter Book title to borrow: ");
        String title = sc.nextLine();

        Book book = findBookByTitle(title);
        if(book != null && loggedInMember.borrowedBook(book)){
            System.out.println("Book borrowed successfully.");
        }
        else{
            System.out.println("Book is either unavailable or borrow limit reached.");
        }


    }
    private static void returnBook(){
        System.out.print("Enter Book title to return: ");
        String title = sc.nextLine();

        Book book = findBookByTitle(title);
        if(book != null && !book.isAvailable){
            loggedInMember.returnBook(book);
            System.out.println("Book returned successfully.");
        }
        else{
            System.out.println("Book not found or it wasn't borrowed.");
        }
    }
}