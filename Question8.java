import java.util.Scanner;
import java.lang.Math;

public class Question8 {
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of first side: ");
        int a = sc.nextInt();

        System.out.print("Enter length of second side: ");
        int b = sc.nextInt();

        System.out.print("Enter length of third side: ");
        int c = sc.nextInt();

        double s = (1.0*(a+b+c))/2;
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));

        System.out.print("The Area of the triangle is: " + area + "cmSquare");

        sc.close();
}
}
