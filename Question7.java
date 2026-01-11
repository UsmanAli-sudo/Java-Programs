import java.util.Scanner;

public class Question7 {
     Scanner sc = new Scanner(System.in);
            public static void main(String[] args){
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter a Number: ");
                int number = sc.nextInt();

                if (number%2 == 0) {
                        System.out.print("Even");
                } else if (number%2 == 1) {
                        System.out.print("Odd");
                }

                sc.close();
}
}
