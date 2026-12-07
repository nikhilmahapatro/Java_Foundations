public class J013_ForLoop {
    public static void main(String[] args) {
        // Simple for loop
        for (int i = 1; i <= 3; i++) {
            System.out.println("for: " + i);
        }

        // Comma-separated for loop
        for (int a = 1, b = 3; a <= 3; a++, b--) {
            System.out.println("comma for: a=" + a + ", b=" + b);
        }

        // Nested for loop (star pattern)
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}