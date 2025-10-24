class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " has been issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not issued.");
        }
    }

    public void displayInfo() {
        System.out.println(title + " by " + author + " | Status: " + (isIssued ? "Issued" : "Available"));
    }
}

class Member {
    private String name;
    private int memberId;

    public Member(String name, int id) {
        this.name = name;
        this.memberId = id;
    }

    public String getName() { return name; }
    public int getMemberId() { return memberId; }

    public void displayMember() {
        System.out.println("Member: " + name + " | ID: " + memberId);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Book b1 = new Book("The Alchemist", "Paulo Coelho");
        Book b2 = new Book("Clean Code", "Robert Martin");

        Member m1 = new Member("Trupti", 101);

        m1.displayMember();
        b1.displayInfo();

        b1.issueBook();
        b1.displayInfo();

        b1.returnBook();
        b1.displayInfo();
    }
}
