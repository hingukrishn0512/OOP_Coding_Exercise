public class Student {
    public int roll;
    public String name;

    public Student(int r, String n) {
        roll = r;
        name = n;
    }

    public void displayStudent() {
        System.out.println(roll + " " + name);
    }
}