public class J003_TypeConverssion {
    public static void main(String[] args) {
        // IMPLICIT CONVERSION
        // (byte to int)
        byte b1 = 24;
        int i1;
        i1 = b1;
        System.out.println(i1);

        // (character to int)
        char c = 'a';
        int i2;
        i2 = c;

        System.out.println(i2);

        // EXPLICIT CONVERSION
        int i3 = 300;
        byte b2;                     // -128 to +127

        b2 = (byte) i3;
        System.out.println(b2);      // 300 % 256 = 44

        // TRUNCATING CONVERSION
        float f = 15.678f;
        int i4;

        i4 = (int) f;
        System.out.println(i4);
    }
}