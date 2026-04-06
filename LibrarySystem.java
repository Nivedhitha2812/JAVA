class LibraryBook {
    int bookId;
    String bookName;
    String author;
    boolean isIssued = false;
    void issueBook() {
        if(isIssued == false) {
            isIssued = true;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book already issued");
        }
    }
    void returnBook() {
        if(isIssued == true) {
            isIssued = false;
            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book was not issued");
        }
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + isIssued);
    }
}
public class LibrarySystem {

    public static void main(String[] args) {

        LibraryBook book1 = new LibraryBook(); 

        book1.bookId = 101;
        book1.bookName = "Java Programming";
        book1.author = "James Gosling";

        book1.displayBook();

        book1.issueBook();

        book1.displayBook();

        book1.returnBook();

        book1.displayBook();
    }
}

