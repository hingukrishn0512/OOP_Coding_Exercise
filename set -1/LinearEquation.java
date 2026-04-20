import java.util.Scanner;

public class LinearEquation {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter a, b, c:");
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();

            System.out.println("Enter d, e, f:");
            double d = sc.nextDouble();
            double e = sc.nextDouble();
            double f = sc.nextDouble();

            double D = a * e - b * d;

            if (D == 0) {
                System.out.println("No unique solution");
            } else {
                double x = (c * e - b * f) / D;
                double y = (a * f - c * d) / D;

                System.out.println("x = " + x);
                System.out.println("y = " + y);
            }
        } // auto close ✅
    }
}