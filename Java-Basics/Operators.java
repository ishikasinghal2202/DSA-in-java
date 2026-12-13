public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;
        System.out.println("         Arithematic Operators-");
        System.out.println("Addition: " + (a+b));
        System.out.println("Subraction: " +(a-b));
        System.out.println("Multiplication: " +(a*b));
        System.out.println("Division: " +(a/b));
        System.out.println("Remainder: " +(a%b));
        System.out.println("");
        System.out.println("         Relational Operators-");
        System.out.println("Is a=b?-" + (a==b));
        System.out.println("Is a not = b?- " + (a!=b));
        System.out.println("Is a greater than b?- " + (a>b));
        System.out.println("Is b greater than a?- " + (a<b));
        System.out.println("a>=b: " + (a>=b));
        System.out.println("a<=b: " + (a<=b));
        System.out.println("");
        System.out.println("         Logical Operators-");
        System.out.println("a>=2 && a<b: " + (a>=2 && a<b));
        System.out.println("a <= 2 || a == b: " + (a <= 2 || a == b));
        System.out.println("!(a <= b): " + !(a <= b));
        System.out.println("");
        System.out.println("         Assignment Operators-");
        System.out.println("a+=6: " + (a+=6));
        System.out.println("a-=6: " + (a-=6));
        System.out.println("a*=6: " + (a*=6));
        System.out.println("");
        System.out.println("         Increement/Decreement Operators-");
        System.out.println("a++: " + (a++));
        System.out.println("a--: " + (a--));
        System.out.println("");
        System.out.println("         Bitwise Operators-");
        System.out.println("AND: " + (a&b));
        System.out.println("OR: " + (a|b));
        System.out.println("XOR: " + (a^b));
        System.out.println("");
        System.out.println("         Shift Operators-");
        System.out.println("Right shift by one bit: " + (a>>1));
        System.out.println("Signed left shift by one bit: " + (a<<1));
        System.out.println("unsigned right shift <<<: " + (a>>>1));
        System.out.println("");
        System.out.println("         Ternary Operators-");
        //variable = condition ? valueIfTrue : valueIfFalse;
        int max = (a > b) ? a : b;
        System.out.println("max: " + max);
    }
}
