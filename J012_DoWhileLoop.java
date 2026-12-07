public class J012_DoWhileLoop {
    public static void main(String[] args) {
        int i1 = 1;
        do {
            System.out.println("do-while: " + i1);
            i1++;
        } while (i1 <= 5);

        int i2 = 1;
        do {
            System.out.println("do-while (false): " + i2);
            i2++;
        } while (i2 >= 5);
    }
}