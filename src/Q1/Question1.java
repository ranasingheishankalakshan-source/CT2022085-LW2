package Q1;

public class Question1 {
    public static void main(String[] args) {
        float A = 5, B = 10, C = 2, X = 4, Y = 3, radius = 7;

        float a = (float) Math.sqrt(Math.pow(B, 2) + 4 * A * C);
        float b = (float) Math.sqrt(X + 4 * Math.pow(Y, 3));
        float c = (float) Math.cbrt(X * Y);
        float d = (float) (Math.PI * Math.pow(radius, 2));

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}