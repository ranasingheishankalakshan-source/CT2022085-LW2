package Q4;
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your weight in pounds: ");
        double weight = input.nextDouble();

        double calories = weight * 19;

        System.out.println("Daily calories needed: " + calories);
    }
}