abstract class LibraryItem10 {
    static int count = 0;

    int id;
    String title;
    int year;

    LibraryItem10() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        count++;
    }

    LibraryItem10(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem10(LibraryItem10 item) {
        this(item.id, item.title, item.year);
    }

    abstract double lateFee(int days);

    abstract void display();
}

class Book10 extends LibraryItem10 {
    String author;
    int pages;

    Book10() {
        super();
        author = "Not Assigned";
        pages = 0;
    }

    Book10(int id, String title, int year,
           String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book10(Book10 b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        System.out.println("Book: " + title);
        System.out.println("Author: " + author);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

class ReferenceBook10 extends Book10 {
    int edition;
    boolean isRestricted;

    ReferenceBook10(int id, String title, int year,
                    String author, int pages,
                    int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        if (isRestricted)
            return 0;

        return super.lateFee(days);
    }

    void display() {
        System.out.println("Reference Book: " + title);
        System.out.println("Edition: " + edition);

        if (isRestricted)
            System.out.println("Cannot be Borrowed");
        else
            System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

class Magazine10 extends LibraryItem10 {
    int issueNumber;
    String publisher;

    Magazine10(int id, String title, int year,
               int issue, String publisher) {
        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        System.out.println("Magazine: " + title);
        System.out.println("Publisher: " + publisher);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }
}

class Main10 {
    public static void main(String[] args) {
        LibraryItem10[] items = {
            new Book10(1, "Java Basics", 2024, "James", 300),

            new ReferenceBook10(2, "Cyber Security", 2025,
                                "Ravi", 400, 2, true),

            new Magazine10(3, "Tech World", 2026, 10,
                           "Tech Publishers")
        };

        for (LibraryItem10 item : items) {
            item.display();
            System.out.println("----------------");
        }

        System.out.println("Total Items: " + LibraryItem10.count);
    }
}