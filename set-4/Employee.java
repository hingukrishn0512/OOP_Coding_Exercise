class Employee {
    String name, dept;

    Employee(String n, String d) {
        name = n;
        dept = d;
    }

    void displayDetails() {
        System.out.println(name + " - " + dept);
    }
}

class Manager extends Employee {
    String project;

    Manager(String n, String d, String p) {
        super(n, d);
        project = p;
    }

    void displayDetails() {
        System.out.println(name + " - " + dept + " - " + project);
    }
}

class Main15 {
    public static void main(String[] args) {
        Employee e = new Employee("A", "IT");
        Manager m = new Manager("B", "IT", "AI");

        e.displayDetails();
        m.displayDetails();
    }
}