public class J002_VariableDatatype {
    public static void main(String[] args) {

        // Integers --> byte, short, int, long
        byte b = 5;
        short s = 10;
        int i = 4000;
        long l = 3412__56_789;            // long 341256789

        // Floating Point Numbers
        float f = 10.54f;                // single precision
        double d1 = 23.0987;              // double precision
        double d2 = 6.022e23;         // 6.022 * 10^23

        // Characters
        char c = 'a';                     // 'a' --> integer --> binary --> store

        // Boolean
        boolean bool1 = false;
        boolean bool2 = true;

        // Binary(2), Octal(8), Hexadecimal (16) number system
        byte b1 = 0b101;                  // Binary
        byte b2 = 07;                     // 0 - 7 --> Octal
        byte b3 = 0XA;                    // Hexadecimal (0 - 15) --> 0-9, A,B,C,D,E,F


        System.out.println("Integer values --> " + b + " , " + s + " , " + i + " , " + l);
        System.out.println("Floating values --> " + f + " , " + d1 + " , " + d2);
        System.out.println("Character value --> " + c);
        System.out.println("Boolean values --> " + bool1 + " , " + bool2);
        System.out.println("Other values --> " + b1 + " , " + b2 + " , " + b3);

    }
}