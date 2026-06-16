package week4;
import java.util.Scanner;

class Employee {
    private String name;
    private int id;
    double baseSalary;

    Employee(String n, int i) {
        this.name = n;
        this.id = i;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    void calculateSalary() {
        System.out.println("Salary: " + baseSalary);
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String n, int i, double b) {
        super(n, i);
        this.bonus = b;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    void calculateSalary() {
        double salary = baseSalary + bonus;
        System.out.println("Manager Salary = " + salary);
    }
}

class Developer extends Employee {
    private int overtimeHours;
    private double rate;

    Developer(String n, int i, int overtimeHours, double rate) {
        super(n, i);
        this.overtimeHours = overtimeHours;
        this.rate = rate;
    }

    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public int getOvertimeHours() {
        return overtimeHours;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }

    @Override
    void calculateSalary() {
        double salary = baseSalary + (overtimeHours * rate);
        System.out.println("Developer Salary = " + salary);
    }
}

public class EmployeeSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Employee Type");
        System.out.println("1. Manager");
        System.out.println("2. Developer");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            Manager m = new Manager("", 0, 0);

            System.out.print("Enter Name: ");
            m.setName(sc.nextLine());

            System.out.print("Enter ID: ");
            m.setId(sc.nextInt());

            System.out.print("Enter Base Salary: ");
            m.baseSalary = sc.nextDouble();

            System.out.print("Enter Bonus: ");
            m.setBonus(sc.nextDouble());

            System.out.println("\nEmployee Details");
            System.out.println("Name: " + m.getName());
            System.out.println("ID: " + m.getId());
            System.out.println("Bonus: " + m.getBonus());

            m.calculateSalary();

        } else if (choice == 2) {

            Developer d = new Developer("", 0, 0, 0);

            System.out.print("Enter Name: ");
            d.setName(sc.nextLine());

            System.out.print("Enter ID: ");
            d.setId(sc.nextInt());

            System.out.print("Enter Base Salary: ");
            d.baseSalary = sc.nextDouble();

            System.out.print("Enter Overtime Hours: ");
            d.setOvertimeHours(sc.nextInt());

            System.out.print("Enter Overtime Rate: ");
            d.setRate(sc.nextDouble());

            System.out.println("\nEmployee Details");
            System.out.println("Name: " + d.getName());
            System.out.println("ID: " + d.getId());
            System.out.println("Overtime Hours: " + d.getOvertimeHours());
            System.out.println("Rate: " + d.getRate());

            d.calculateSalary();

        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}