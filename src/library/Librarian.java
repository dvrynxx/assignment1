package library;

public class Librarian {
    private String name;
    private double salary;
    private int experienceYears;
    private boolean onDuty;

    public Librarian() {
        this.name = "Unknown";
        this.salary = 0;
        this.experienceYears = 0;
        this.onDuty = false;
    }

    public Librarian(String name, double salary, int experienceYears, boolean onDuty) {
        setName(name);
        setSalary(salary);
        setExperienceYears(experienceYears);
        this.onDuty = onDuty;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public boolean isOnDuty() {
        return onDuty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cant be negative.Value not changed.");
        }
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears >= 0) {
            this.experienceYears = experienceYears;
        } else {
            System.out.println("Experience cant be negative.Value not changed.");
        }
    }

    public void setOnDuty(boolean onDuty) {
        this.onDuty = onDuty;
    }

    public double getYearlySalary() {
        return salary * 12;
    }

    public void giveRaise(double percent) {
        if (percent > 0) {
            salary = salary + salary * percent / 100;
        } else {
            System.out.println("Raise percent must be positive.");
        }
    }

    public void changeShift() {
        onDuty = !onDuty;
        if (onDuty) {
            System.out.println(name + " started the shift.");
        } else {
            System.out.println(name + " finished the shift.");
        }
    }
}
