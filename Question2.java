import java.util.Scanner;
import java.lang.Math;

public class Question2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        int radius = sc.nextInt();

        double circumference = 2*Math.PI*radius;
        double area = Math.PI*Math.pow(radius,2);

        System.out.println("The Circumference of the circle is: " + circumference + "cm");
        System.out.print("The Area of the circle is: " + area + "cmSquare");

        sc.close();
    }
}
