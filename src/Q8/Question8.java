package Q8;
import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double r = input.nextDouble();

        double volume = (4.0 / 3.0) * (Math.PI * Math.pow(r, 3));

        System.out.println("The volume is: " + volume);
    }
}