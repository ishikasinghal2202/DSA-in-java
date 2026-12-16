public class Loops {
    public static void main(String[] args) {
        // For loop
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        // While loop
        System.out.println("While Loop:");
        int a = 1;
        while (a <= 5) {
            System.out.println(a);
            a++;
        }
        // Do-while loop
        System.out.println("Do-While Loop:");
        int b = 1;
        do {
            System.out.println(b);
            b++;
        } while (b <= 5);
        // Reverse order
        System.out.println("Reverse Order:");
        for (int i = 5; i >= 1; i--) {
            System.out.println(i);
        }
        // Even numbers
        System.out.println("Even Numbers:");
        for (int i = 2; i <= 10; i += 2) {
            System.out.println(i);
        }
        // Odd numbers
        System.out.println("Odd Numbers:");
        for (int i = 1; i <= 10; i += 2) {
            System.out.println(i);
        }
    }
}
