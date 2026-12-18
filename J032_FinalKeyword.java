public class J032_FinalKeyword {
    public static void main(String[] args) {
        Random r1 = new Random();
        System.out.println(r1.PI_VALUE);

        final int x;
        x = 4;
        System.out.println(x);
    }

    static class Random {
        final double PI_VALUE;

        Random() {
            this.PI_VALUE = 3.14;
        }
    }
}