import java.util.Scanner;

public class Question3 {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Selling Price: ");
        int sp = sc.nextInt();

        System.out.print("Enter Discount Percentage: ");
        int dp = sc.nextInt();

        double discount = sp - (1.0 * dp/100 * sp);
        System.out.print("Discount is: " + discount);

        sc.close();
     }

} 
