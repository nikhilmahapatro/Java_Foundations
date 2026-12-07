public class J007_BitwiseOperators {
    public static void main(String[] args) {
        /*
           Bitwise operations -->
           &, |, ^, ~
           <<, >>, >>>
           &=, |=, ^=, ~=, <<=, >>=, >>>=
        */

        int a = 2;                  // 10 --> 00000000 00000000 00000000 00000010
        int b = 3;                  // 11 --> 00000000 00000000 00000000 00000011

        int c = a & b;              // 10 --> 2
        int d = a | b;              // 11 --> 3
        int e = a ^ b;              // 01 --> 1
        int f1 = ~a;                // 11111111 11111111 11111111 11111101 --> -3
        int f2 = ~b;                // 11111111 11111111 11111111 11111100 --> -4

        System.out.println(c + " , " + d + " , " + e + " , " + f1 + " , " + f2 + " ");

        // Left Shift (<<)
        int g = 15;                 // 00000000 00000000 00000000 00001111 --> 15
        int g1 = 15;
        int g2 = g << 33;           // g = g << 33 == 33%32 == g << 1
        System.out.println(g1 + " , " + g2 + " ");

        // Right Shift (>>)
        byte h = -128;
        int h1 = (byte)(h << 1);
        int h2 = (byte)(h >>> 1);

        System.out.println(h1 + " , " + h2 + " ");
    }
}