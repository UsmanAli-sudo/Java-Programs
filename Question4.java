import java.util.Scanner;

public class Question4 {
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter Discount Percent: ");
        int dp = sc.nextInt();

        System.out.print("Enter Discount : ");
        int d = sc.nextInt();

        double ap = d/(1-1.0*dp/100);
        System.out.print("Actual Price is: " + ap);

        sc.close();
     }
}
