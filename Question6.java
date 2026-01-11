import java.util.Scanner;

public class Question6 {
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of first side: ");
        int a = sc.nextInt();

        System.out.print("Enter length of second side: ");
        int b = sc.nextInt();

        System.out.print("Enter height: ");
        int h = sc.nextInt();

        double area = h*(1.0*(a+b)/2);
        System.out.print("The area is: " + area + " cmSquare");

        sc.close();
}
}
