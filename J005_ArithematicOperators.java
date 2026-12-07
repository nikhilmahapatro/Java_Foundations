public class J005_ArithematicOperators {
    public static void main(String[] args) {
        /*
           Arithematic Operators -->
           +, -, *, /, %,
           +=, -=, *=, /=, %=,
           ++, --
        */

        int a = 5;
        int b = 10;

        int c = a + b; // 15
        int d = a - b; // -5
        int e = a * b; // 50
        int f = b / a; // 2
        int g = b % a; // 0

        System.out.println(c + " , " + d + " , " + e + " , " + f + " , " + g);

        int h = a + 2;

        //h = h + 2; // Since this is okay in CSE
        h += 2; // h = h + 2; // h = 9

        h -= 2; // h = h - 2; // 7

        h *= 3; // h = h * 3;
        h /= 5; // h = h / 5;
        h %= 5; // h = h % 5;

        System.out.println(h);

        // Pre & Post increment/decrement.

        int j = 7;
        j++;                  // Postfix increment
        ++j;                  // Prefix increment

        // j = 9
        int k = j++; // k = j; j = j + 1;
        System.out.println(j + " , " + k);             // 10, 9

        int l = ++j; // l = j + 1;

        System.out.println(j + " , " + l);             // 11, 11
    }
}