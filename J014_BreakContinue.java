
public class J014_BreakContinue {
    public static void main(String[] args) {

        // CONTINUE
        int i1=1;
        for (i1 = 1; i1 <= 10; i1++) {
            if (i1 == 5) {
                continue;
            }
            System.out.println(i1);
        }



        // BREAK
        // Whether a number is prime or not
        int p = 7;
        int i2;

        // 2, 3, 4, 5, 6
        for (i2 = 2; i2 < p; i2++) {

            if (p % i2 == 0) {
                System.out.println("The number is not prime");
                break;
            }
        }

        if (i2 == p) {
            System.out.println("The number is prime");
        }
    }
}
