package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Books ===");
        Book book1 = new Book();
        Book book2 = new Book("Java Basics", "John Smith", 350, 25.5, true);
        Book book3 = new Book("Clean Code", "Robert Martin", 464, 40.0, true);
        Book book4 = new Book("The Hobbit", "J.R.R. Tolkien", 310, 15.0, false);

        System.out.println(book1.getInfo());
        System.out.println(book2.getInfo());

        System.out.println("Before: " + book1.getInfo());
        book1.setTitle("Algorithms");
        book1.setAuthor("Thomas Cormen");
        book1.setPages(1300);
        book1.setPrice(60.0);
        System.out.println("After: " + book1.getInfo());

        System.out.println("Trying invalid value:");
        book1.setPages(-5);
        System.out.println("Pages are still " + book1.getPages());

        System.out.println("=== Member (data from Scanner) ===");
        Member member1 = new Member();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        member1.setName(name);
        member1.setAge(age);
        System.out.println("Member: " + member1.getName() + ", age " + member1.getAge()
                + ", borrowed: " + member1.getBorrowedCount());

        Member member2 = new Member("Aigerim", 20, 2, true);
        System.out.println("Member: " + member2.getName() + ", age " + member2.getAge()
                + ", borrowed: " + member2.getBorrowedCount() + ", has fine: " + member2.isHasFine());

        System.out.println("=== Member methods ===");
        System.out.println(member1.getName() + " can borrow: " + member1.canBorrow());
        System.out.println(member2.getName() + " can borrow: " + member2.canBorrow());
        member1.takeBook(book2);
        member1.takeBook(book2);   // already borrowed
        member1.takeBook(book4);   // not available
        member2.takeBook(book3);   // member2 has a fine
        member1.giveBack(book2);
        System.out.println("Borrowed by " + member1.getName() + ": " + member1.getBorrowedCount());

        System.out.println("Before: fine = " + member2.isHasFine());
        member2.setHasFine(false);
        System.out.println("After: fine = " + member2.isHasFine());
        member2.takeBook(book3);

        System.out.println("=== Librarians ===");
        Librarian librarian1 = new Librarian();
        Librarian librarian2 = new Librarian("Dana", 1500.0, 4, false);
        librarian1.setName("Marat");
        librarian1.setSalary(1200.0);
        librarian1.setExperienceYears(2);

        System.out.println(librarian1.getName() + " salary: " + librarian1.getSalary()
                + ", yearly: " + librarian1.getYearlySalary());
        System.out.println(librarian2.getName() + " salary: " + librarian2.getSalary()
                + ", yearly: " + librarian2.getYearlySalary());
        librarian2.giveRaise(10);
        System.out.println("Dana salary after raise: " + librarian2.getSalary());
        librarian2.changeShift();
        librarian2.changeShift();

        System.out.println("=== Array of books ===");
        Book[] books = {book1, book2, book3, book4};
        double totalPrice = 0;
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].getInfo());
            totalPrice = totalPrice + books[i].getPrice();
        }
        System.out.println("Total price of all books: " + totalPrice + "$");

        System.out.println("=== Static method ===");
        System.out.println("Total books created: " + Book.getTotalBooks());

        scanner.close();
    }
}
