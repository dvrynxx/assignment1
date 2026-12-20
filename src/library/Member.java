package library;

public class Member {
    private String name;
    private int age;
    private int borrowedCount;
    private boolean hasFine;

    private static final int MAX_BOOKS = 3;

    public Member() {
        this.name = "Unknown";
        this.age = 18;
        this.borrowedCount = 0;
        this.hasFine = false;
    }

    public Member(String name, int age, int borrowedCount, boolean hasFine) {
        setName(name);
        setAge(age);
        setBorrowedCount(borrowedCount);
        this.hasFine = hasFine;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public boolean isHasFine() {
        return hasFine;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 5 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Value not changed.");
        }
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount >= 0 && borrowedCount <= MAX_BOOKS) {
            this.borrowedCount = borrowedCount;
        } else {
            System.out.println("Invalid number of borrowed books. Value was not changed.");
        }
    }

    public void setHasFine(boolean hasFine) {
        this.hasFine = hasFine;
    }

    public boolean canBorrow() {
        return borrowedCount < MAX_BOOKS && !hasFine;
    }

    public void takeBook(Book book) {
        if (!canBorrow()) {
            System.out.println(name + " cannot borrow books now.");
        } else if (book.borrowBook()) {
            borrowedCount++;
            System.out.println(name + " borrowed \"" + book.getTitle() + "\".");
        } else {
            System.out.println("\"" + book.getTitle() + "\" is not available.");
        }
    }

    public void giveBack(Book book) {
        if (borrowedCount > 0) {
            book.returnBook();
            borrowedCount--;
            System.out.println(name + " returned \"" + book.getTitle() + "\".");
        } else {
            System.out.println(name + " has no books to return.");
        }
    }
}
