import java.util.Scanner;

class Employee {
    private String name;
    private double salary;

    void readEmployeeData() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter name: ");
            name = sc.nextLine();

            System.out.print("Enter salary: ");
            salary = sc.nextDouble();
        }
    }

    void displayEmployeeData() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.readEmployeeData();
        e.displayEmployeeData();
    }
}