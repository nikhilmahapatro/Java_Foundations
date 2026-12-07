public class J008_LogicalOperators {
    public static void main(String[] args) {
        /*
           Logical Operators --> &&, ||
        */

        int a = 25;
        int b = 10;
        int c = 15;

        boolean d1 = (a < b) && (b < c);            // Short-Circuit
        boolean d2 = (a < b) || (b < c);            // Short-Circuit

        boolean d3 = (a < b) & (b < c);             // No Short-Circuit
        boolean d4 = (a < b) | (b < c);             // No Short-Circuit

        System.out.println(d1 + " , " + d2 + " , " + d3 + " , " + d4);
    }
}