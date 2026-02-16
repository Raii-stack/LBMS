package Member;

import Book.bookInfo;
import Book.setBookInfo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class memberInfo {
    private final String memberName;
    private String memberID;
    private final String memberType;
    private static final Scanner in = new Scanner(System.in);
    private String memberIDCopy;
    private String memberNameCopy;
    public memberInfo(String memberName,  String memberType, String memberID) {
        this.memberName = memberName;
        this.memberID = memberID;
        this.memberType = memberType;
    }

   public static class BorrowedBookDetails {
        private final String title;
        private final String borrowerID;
       private final String ISBN;
       private final String author;
       private final int yearPublished;

        private BorrowedBookDetails(String title, String borrowerID, int yearPublished, String ISBN, String author) {
            this.title = title;
            this.borrowerID = borrowerID;
            this.yearPublished = yearPublished;
            this.ISBN = ISBN;
            this.author = author;
        }
   }

    public String getMemberID() {
        memberID = memberIdGenerator();
        return memberID;
    }

    private String memberIdGenerator() {
        return "M" + String.format("%05d", (int)(Math.random() * 100000));
    }

    public static String membershipType() {
        String[] membershipTypes = {"[1] Student", "[2] Faculty", "[3] Staff"};
        for (String membershipType : membershipTypes) {
            System.out.println(membershipType);
        }

        while (true) {
            System.out.print("Enter the membership type: ");
            try {
                int membershipType = in.nextInt();
                switch (membershipType) {
                    case 1:
                        return "Student";
                    case 2:
                        return "Faculty";
                    case 3:
                        return "Staff";
                    default:
                        System.out.println("Invalid membership type. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                in.nextLine(); // Clear the invalid input
            }
        }
    }

    public void displayMemberInfo() {
        System.out.println("\n----------------------------\n");
        System.out.println("Member Name: " + memberName);
        System.out.println("Member ID: " + memberID);
        System.out.println("Member Type: " + memberType);
    }

    public void showAllMemberInfo(setMemberInfo memberManager) {
        ArrayList<memberInfo> memberList = memberManager.getMemberList();
        if (memberList.isEmpty()) {
            System.out.println("\nNo members are currently available in the library.");
            return;
        }
        for (memberInfo member : memberList) {
            System.out.println("All members in the library:");
            member.displayMemberInfo();
        }
    }

    public void searchMember(setMemberInfo memberManager, String memberName){
        ArrayList<memberInfo> members = memberManager.getMemberList();
        boolean found = false;
        for (memberInfo member : members){
            if (memberName.equalsIgnoreCase(member.memberName)){
                found = true;
                member.displayMemberInfo();
                memberNameCopy = member.memberName;
                memberIDCopy = member.memberID;
                break;
            }
        }
        if (!found){
            System.out.println("Member not found.");
        }
    }

    public String getEncodedMemberName() { return memberNameCopy; }
    public String getEncodedMemberID() { return memberIDCopy; }
    private final ArrayList<BorrowedBookDetails> mbr= new ArrayList<>();

    private void setMemberBorrowedBook(String title, String borrowerID, int yearPublished, String ISBN, String author){
        mbr.add(new BorrowedBookDetails(title, borrowerID, yearPublished, ISBN, author));
    }

    public void showSearchedMemberBooks(setBookInfo bkManager, String memberName, String memberID){
        ArrayList<bookInfo> books = bkManager.getBorrowedBooks();
        mbr.clear();

        boolean hasBorrowedBooks = false;
        System.out.println("\nBooks borrowed by " + memberName + ":");

        for (bookInfo book : books){
            if (book.getBorrowerID().equalsIgnoreCase(memberID)){
                setMemberBorrowedBook(
                        book.getTitle(),
                        book.getBorrowerID(),
                        book.getYearPublished(),
                        book.getISBN(),
                        book.getAuthor()
                );
                hasBorrowedBooks = true;
            }
        }
        if (!hasBorrowedBooks){
            System.out.println("No books borrowed by this member.");
        }
        else {
            System.out.println("---------------------------------------");
            System.out.println("Total books borrowed: " + mbr.size());
            System.out.println("Borrowed Books Details:");
            for (BorrowedBookDetails book : mbr){
                System.out.println("Title: " + book.title);
                System.out.println("Author: " + book.author);
                System.out.println("ISBN: " + book.ISBN);
                System.out.println("Year Published: " + book.yearPublished);
                System.out.println("Borrower ID: " + book.borrowerID);
                System.out.println("---------------------------------------");
            }
            System.out.println("Press Enter to return to the main menu...");
        }
    }
}
