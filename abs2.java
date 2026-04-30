abstract class Employee {

    abstract double calculateSalary();

    void show() {
        System.out.println("This is an employee.");
    }
}

class FullTimeEmployee extends Employee {

    private double salary;

    public FullTimeEmployee(double salary) {
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }
}

class PartTimeEmployee extends Employee {

    private int hours;
    private double hourlyRate;

    public PartTimeEmployee(int hours, double hourlyRate) {
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    double calculateSalary() {
        return hourlyRate * hours;
    }

    @Override
    void show() {
        System.out.println("This is a part-time employee");
    }
}

public class abs2 {
    public static void main(String[] args) {

        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee(1000);
        System.out.println(fullTimeEmployee.calculateSalary());
        fullTimeEmployee.show();

        PartTimeEmployee partTimeEmployee = new PartTimeEmployee(10, 100);
        System.out.println(partTimeEmployee.calculateSalary());
        partTimeEmployee.show();
    }
}