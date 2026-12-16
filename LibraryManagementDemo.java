import java.util.Scanner;

abstract class LibraryItem {
    abstract double calculateFine(int daysLate);
    abstract void displayItem();
}

class Book extends LibraryItem {
    private String title;
    private double finePerDay = 2.0;

    Book(String title) {
        this.title = title;
    }

    double calculateFine(int daysLate) {
        return Math.max(0, daysLate) * finePerDay;
    }

    void displayItem() {
        System.out.println("Item Type: Book");
        System.out.println("Title: " + title);
    }
}

class Magazine extends LibraryItem {
    private String title;
    private double finePerDay = 1.0;

    Magazine(String title) {
        this.title = title;
    }

    double calculateFine(int daysLate) {
        return Math.max(0, daysLate) * finePerDay;
    }

    void displayItem() {
        System.out.println("Item Type: Magazine");
        System.out.println("Title: " + title);
    }
}

class DVD extends LibraryItem {
    private String title;
    private double finePerDay = 5.0;

    DVD(String title) {
        this.title = title;
    }

    double calculateFine(int daysLate) {
        return Math.max(0, daysLate) * finePerDay;
    }

    void displayItem() {
        System.out.println("Item Type: DVD");
        System.out.println("Title: " + title);
    }
}

public class LibraryManagementDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book title: ");
        LibraryItem book = new Book(sc.nextLine());

        System.out.print("Enter Magazine title: ");
        LibraryItem magazine = new Magazine(sc.nextLine());

        System.out.print("Enter DVD title: ");
        LibraryItem dvd = new DVD(sc.nextLine());

        System.out.print("Enter number of days late for Book: ");
        int bookDays = sc.nextInt();

        System.out.print("Enter number of days late for Magazine: ");
        int magazineDays = sc.nextInt();

        System.out.print("Enter number of days late for DVD: ");
        int dvdDays = sc.nextInt();

        System.out.println("\\n--- Library Item Details ---");
        book.displayItem();
        System.out.printf("Fine: %.2f%n%n", book.calculateFine(bookDays));

        magazine.displayItem();
        System.out.printf("Fine: %.2f%n%n", magazine.calculateFine(magazineDays));

        dvd.displayItem();
        System.out.printf("Fine: %.2f%n", dvd.calculateFine(dvdDays));

        sc.close();
    }
}
