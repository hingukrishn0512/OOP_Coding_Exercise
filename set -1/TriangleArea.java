import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter sides a, b, c: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();

            if (a + b > c && a + c > b && b + c > a) {
                double s = (a + b + c) / 2;
                double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

                System.out.println("Area = " + area);
            } else {
                System.out.println("Invalid triangle");
            }
        }
    }
}