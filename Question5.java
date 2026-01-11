import java.util.Scanner;

public class Question5 {
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);

        System.out.print("Enter Voltage: ");
        int volt = sc.nextInt();

        System.out.print("Enter Current : ");
        int amp = sc.nextInt();

        int watt = volt*amp;
        System.out.print("Power Conumption is: " + watt + " watt");

        sc.close();
}
}
