import java.util.Scanner;
public class conditional_statement{
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        }
        else {
            System.out.print("You are not eligible to vote yet!");
        }
    }
}
