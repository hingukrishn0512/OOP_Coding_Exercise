import java.util.Scanner;

public class MeterToFeet {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter distance in meters: ");
            double meter = sc.nextDouble();

            double feet = meter * 3.28084;

            System.out.printf("Distance in feet = %.2f", feet);
        }
    }
}