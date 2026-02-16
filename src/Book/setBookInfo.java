package Book;

import java.util.ArrayList;
import java.util.Scanner;

public class setBookInfo {
    private final ArrayList<bookInfo> bookList = new ArrayList<>();
    private final ArrayList<bookInfo> borrowedBooks = new ArrayList<>();
    private static final Scanner in = new Scanner(System.in);
    private int bookNo = 0;

    public void addBookInfo(int numBooks){
        bookInfo bk = new bookInfo("", "", 0 , 0, "");
        System.out.println("\n====Please enter book information====");
        for (int i = 0; i < numBooks; i++) {
            String ISBN = bk.getISBN();
            System.out.println("\nBook No." + (bookList.size() + 1));
            System.out.print("Enter book title: ");
            String title = in.nextLine();
            System.out.print("Enter book author: ");
            String author = in.nextLine();
            System.out.print("Enter book publication year: ");
            int yrPub = in.nextInt();
            System.out.println("ISBN assigned: " + ISBN);
            in.nextLine();
            bookInfo newBk = new bookInfo(title, author, yrPub, ++bookNo, ISBN);
            bookList.add(newBk);
        }
    }

    public void movedToBorrowed(bookInfo bk, String memberID, String memberName){
        if (bookList.remove(bk)){
            bk.setBorrowed(memberID);
            borrowedBooks.add(bk);
            System.out.println("Book successfully borrowed by " + memberName + ".");
        }
    }

    public void movedToAvailable(bookInfo bk){
        if (borrowedBooks.remove(bk)){
         bk.returnBook();
         bookList.add(bk);
         System.out.println("Book successfully returned.");
        }
    }

    public ArrayList<bookInfo> getBorrowedBooks() {
        return borrowedBooks;
    }

    public ArrayList<bookInfo> getAvailableBooks() {
        return bookList;
    }
}
