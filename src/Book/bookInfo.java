package Book;

import java.util.ArrayList;
import java.util.Random;

public class bookInfo {
    private final String title;
    private final String author;
    private String iSBN;
    private final int yrPub;
    private final int bookNo;
    private boolean isBorrowed;
    private String borrowerID;

    public bookInfo(String title, String author, int yrPub, int bookNo, String iSBN){
        this.title = title;
        this.author = author;
        this.iSBN =  iSBN;
        this.yrPub = yrPub;
        this.bookNo = bookNo;
        this.isBorrowed = false;
        this.borrowerID = null;
    }

    public int getYearPublished() { return yrPub; }
    public String getAuthor() { return author; }
    public String getTitle() { return title; }

    public String getBorrowerID() { return borrowerID; }

    public void setBorrowed(String borrowerID){
        this.borrowerID = borrowerID;
        this.isBorrowed = true;
    }

    public void returnBook(){
        this.isBorrowed = false;
        this.borrowerID = null;
    }

    public String getISBN(){
        iSBN = iSBNGenerator();
        return iSBN;
    }

    private String iSBNGenerator() {
        Random rand = new Random();
        StringBuilder isbn = new StringBuilder("978");

        for(int i = 0; i < 9; i++) {
            isbn.append(rand.nextInt(10));
        }

        int sum = 0;
        for(int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        int checkDigit = (10 - (sum % 10)) % 10;
        isbn.append(checkDigit);

        return isbn.substring(0, 3) + "-" +
                isbn.charAt(3) + "-" +
                isbn.substring(4, 8) + "-" +
                isbn.substring(8, 12) + "-" +
                isbn.charAt(12);
    }

    public void showAvailableBook(){
        if (!isBorrowed){
            display_book();
        }
    }

    public void display_book(){
        System.out.println("\nBook No: " + bookNo);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + iSBN);
        System.out.println("Year Published: " + yrPub);
        System.out.println("Status: " + (isBorrowed ? "Borrowed" : "Available"));
    }


    public void searchBook(setBookInfo bookList , String bookSearch){
        ArrayList<bookInfo> books = bookList.getAvailableBooks();
        for (bookInfo book : books) {
            if (book.title.equalsIgnoreCase(bookSearch)) {
                book.display_book();
                return;
            }
        }
        System.out.println("\nBook not found.");
    }
}
