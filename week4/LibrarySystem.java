package week4;

class LibraryItem {
    String title;
    String author;
    int id;

    LibraryItem(String t, String a, int i) {
        title = t;
        author = a;
        id = i;
    }

    void getInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ID: " + id);
    }
}

class Book extends LibraryItem {
    Book(String t, String a, int i) {
        super(t, a, i);
    }

    void getInfo() {
        System.out.println("Book Details");
        super.getInfo();
    }
}

class Magazine extends LibraryItem {
    int issueNo;

    Magazine(String t, String a, int i, int issue) {
        super(t, a, i);
        issueNo = issue;
    }

    void getInfo() {
        System.out.println("Magazine Details");
        super.getInfo();
        System.out.println("Issue No: " + issueNo);
    }
}

class Newspaper extends LibraryItem {
    String frequency;

    Newspaper(String t, String a, int i, String f) {
        super(t, a, i);
        frequency = f;
    }

    void getInfo() {
        System.out.println("Newspaper Details");
        super.getInfo();
        System.out.println("Frequency: " + frequency);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {

        Book b = new Book("Death Note", "kira", 101);
        Magazine m = new Magazine("Tech Mag", "arlon", 202, 45);
        Newspaper n = new Newspaper("Kantipur", "Editor", 303, "Daily");

        b.getInfo();
        System.out.println();

        m.getInfo();
        System.out.println();

        n.getInfo();
    }
}