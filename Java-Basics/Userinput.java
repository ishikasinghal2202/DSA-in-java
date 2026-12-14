import java.util.Scanner;
public class userinput{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        String age = sc.nextLine();
        System.out.println("             Student Details: ");
        System.out.println("Name: " +name);
        System.out.print("Age: " +age);
        sc.close();
        
    }
}
