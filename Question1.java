import java.util.Scanner;

class Question1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter Obtained Mark: ");
        int om = sc.nextInt();

        System.out.print("Enter Maximum Marks: ");
        int mm = sc.nextInt();

        double percentage = 1.0 * om/mm *100;
        System.out.println(percentage);

        sc.close();
    }
}