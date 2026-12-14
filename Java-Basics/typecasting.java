public class TypeCasting {
    public static void main(String[] args) {

        // Widening Type Casting
        int a = 10;
        double b = a;
        System.out.println("int to double: " + b);

        int c = 20;
        float d = c;
        System.out.println("int to float: " + d);

        int e = 30;
        long f = e;
        System.out.println("int to long: " + f);

        // Narrowing Type Casting
        double g = 25.75;
        int h = (int) g;
        System.out.println("double to int: " + h);

        double i = 15.5;
        float j = (float) i;
        System.out.println("double to float: " + j);

        float k = 12.8f;
        int l = (int) k;
        System.out.println("float to int: " + l);

        long m = 100;
        int n = (int) m;
        System.out.println("long to int: " + n);

        // Character Conversion
        int o = 65;
        char p = (char) o;
        System.out.println("int to char: " + p);

        char q = 'A';
        int r = q;
        System.out.println("char to int: " + r);

        // String Conversion
        String s = "Ishika";
        char t = s.charAt(0);
        System.out.println("String to char: " + t);

        String u = "100";
        int v = Integer.parseInt(u);
        System.out.println("String to int: " + v);

        String w = "25.75";
        double x = Double.parseDouble(w);
        System.out.println("String to double: " + x);

        int y = 50;
        String z = String.valueOf(y);
        System.out.println("int to String: " + z);
    }
}
