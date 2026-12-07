public class J006_RelationalOperators {
    public static void main(String[] args) {
        /*
           Relational Operators -->
           ==, !=, <, > , <=, >=
        */

        int a = 10;
        int b = 10;

        boolean c = (a == b);
        System.out.println(c);        // true

        boolean d = (a != b);
        System.out.println(d);        // false

        boolean e = (a < b);
        System.out.println(e);        // false

        boolean f = (a > b);
        System.out.println(d);        // false

        boolean g = (a >= b);
        System.out.println(g);        // true

        boolean h = (a <= b);
        System.out.println(h);        // true
    }
}