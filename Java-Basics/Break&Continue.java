public class BreakContinue{
    public static void main(String[] args) {
        for (int i=0; i<=20; i++) {
            if (i==12) {
                break;
            }
            System.out.println(i);
        }
       for(int i=0; i<=20; i++) {
           if(i==12) {
               continue;
           }
           System.out.println(i);
       }
    }
}
