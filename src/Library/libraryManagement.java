package Library;

import Book.setBookInfo;
import Book.bookInfo;
import Member.setMemberInfo;
import Member.memberInfo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class libraryManagement {
    private int member, numbook, select;
    private final setBookInfo bk = new setBookInfo();
    private final setMemberInfo mbr = new setMemberInfo();
    private final memberInfo memberInfo = new memberInfo("", "", "");
    private final bookInfo bkinfo = new bookInfo("", "", 0, 0, "");
    Scanner in = new Scanner(System.in);

    public void input() {
        System.out.println("Welcome to Library Management System!");
        mainMenu();
    }

    private void mainMenu() {
        do {
            try {
                System.out.println("\nPlease select an option:");
                System.out.println("""
                         [1] Add a book\
                        
                         [2] Add a member\
                        
                         [3] View all books\
                        
                         [4] View all members\
                        
                         [5] Search for a member\
                        
                         [6] Search for a book\
                        
                         [7] Exit\
                        """);
                System.out.print("Enter your choice: ");
                select = in.nextInt();
                in.nextLine();

                if (select == 7) {
                    break;
                }

                switch (select) {
                    case 1:
                        addBooks();
                        break;
                    case 2:
                        addMembers();
                        break;
                    case 3:
                        viewAllBooks();
                        promptReturn();
                        break;
                    case 4:
                        memberInfo.showAllMemberInfo(mbr);
                        promptReturn();
                        break;
                    case 5:
                        searchMember();
                        searchMemberSubMenu(memberInfo);
                        break;
                    case 6:
                        searchBookInfo();
                        promptReturn();
                        break;
                    default:
                        System.out.println("\nInvalid input. Please enter a number between 1 and 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nError: Please enter a valid number.");
                in.nextLine();
            }
        } while (true);
        System.out.println("\nThank you for using the Library Management System!");
    }

    private void viewAllBooks() {
        ArrayList<bookInfo> allBooks = new ArrayList<>();
        ArrayList<bookInfo> availableBooks = bk.getAvailableBooks();
        ArrayList<bookInfo> borrowedBooks = bk.getBorrowedBooks();
        allBooks.addAll(availableBooks);
        allBooks.addAll(borrowedBooks);

        System.out.println("\n====== ALL BOOKS IN LIBRARY ======");
        for (bookInfo book : allBooks) {
            book.display_book();
        }

        System.out.println("\n====== SUMMARY ======");
        System.out.println("Total Books: " + allBooks.size());
        System.out.println("Available Books: " + availableBooks.size());
        System.out.println("Borrowed Books: " + borrowedBooks.size());
    }


    private void addMembers() {
        while (true) {
            try {
                System.out.print("Enter number of members to be added (0 to go back): ");
                member = in.nextInt();
                in.nextLine();

                if (member == 0) {
                    return;
                }

                if (member < 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }

                mbr.addMemberInfo(member);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                member = in.nextInt();
                in.nextLine();
            }
        }
    }

    private void promptReturn() {
        System.out.print("\nPress Enter to return to the main menu...");
        in.nextLine();
    }

    private void addBooks() {
        while (true) {
            try {
                System.out.print("Enter number of books to be added (0 to go back): ");
                numbook = in.nextInt();

                if (numbook == 0) {
                    return;
                }

                if (numbook < 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }

                bk.addBookInfo(numbook);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                in.nextLine();
            }
        }
    }

    private void searchBookInfo() {
        System.out.print("\nEnter any book details: ");
        String title = in.nextLine();
        bkinfo.searchBook(bk, title);
    }

    private void searchMember() {
        System.out.print("\nEnter member name: ");
        String memberName = in.nextLine();
        memberInfo.searchMember(mbr, memberName);
    }

    private void searchMemberSubMenu(memberInfo foundMember) {
        memberInfo.showSearchedMemberBooks(bk, foundMember.getEncodedMemberName(), foundMember.getEncodedMemberID());
        while (true) {
            System.out.println("====Member Options====");
            System.out.println("""
                     [1] View all books available\
                    
                     [2] Borrow a book\
                    
                     [3] Return a book\
                    
                     [4] Back to main menu\
                    """);
            System.out.print("Enter your choice: ");
            select = in.nextInt();
            in.nextLine();
            if (select == 4) {
                break;
            }

            switch (select) {
                case 1:
                    bk.getAvailableBooks().forEach(bookInfo::showAvailableBook);
                    promptReturn();
                    break;
                case 2:
                   borrowBook(foundMember.getEncodedMemberID());
                    break;
                case 3:
                    returnBook(foundMember.getEncodedMemberID(), foundMember.getEncodedMemberName());
                    break;
                default:
                    System.out.println("\nInvalid input. Please enter a number between 1 and 4.");
            }
        }


    }

    private void borrowBook(String memberID){
        ArrayList<bookInfo> books = bk.getAvailableBooks();
        if (books.isEmpty()){
            System.out.println("No books available for borrowing.");
            return;
        }

        System.out.println("\nBooks available for borrowing:");
        for (bookInfo book : books){
            book.display_book();
        }

        while (true) {
            System.out.println("====Member Options====");
            System.out.println("""
                     [1] Select Book to Borrow\
                     [2] Back\
                    """);
            System.out.print("Enter your choice: ");
            select = in.nextInt();
            in.nextLine();
            if (select == 2) {
                break;
            }
            if (select == 1) {
                System.out.print("Enter book title: ");
                String bookTitle = in.nextLine();
                processBookBorrowing(bookTitle, memberID, memberInfo.getEncodedMemberName());
            } else {
                System.out.println("\nInvalid input. Please enter a number between 1 and 2.");
            }
        }
    }

    private void processBookBorrowing(String bookTitle, String memberID, String memberName){
        for (bookInfo book : new ArrayList<>(bk.getAvailableBooks())){
            if (book.getTitle().equalsIgnoreCase(bookTitle)){
                bk.movedToBorrowed(book, memberID, memberName);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    private void returnBook(String memberID, String memberName){
        memberInfo.showSearchedMemberBooks(bk, memberName, memberID);
        while (true) {
            System.out.println("====Member Options====");
            System.out.println("""
                     [1] Select Book to Return\
                     [2] Back\
                    """);
            System.out.print("Enter your choice: ");
            select = in.nextInt();
            in.nextLine();
            if (select == 2) {
                break;
            }
            if (select == 1) {
                System.out.print("Enter book title: ");
                String bookTitle = in.nextLine();
                processBookReturning(bookTitle, memberID);
            }
        }
    }

    private void processBookReturning(String bookTitle, String IDno){
        for (bookInfo book : new ArrayList<>(bk.getBorrowedBooks())){
            if (book.getTitle().equalsIgnoreCase(bookTitle) && book.getBorrowerID().equalsIgnoreCase(IDno)){
                bk.movedToAvailable(book);
                return;
            }
        }
        System.out.println("Book not found or not borrowed by member.");
    }
}
