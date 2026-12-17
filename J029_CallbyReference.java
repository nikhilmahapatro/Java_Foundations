
// CALL BY REFERENCE
// Java can give a taste of call-by-reference for non-primitive datatypes but the underlying principle beneath it is call-by-value.

public class J029_CallbyReference {
    public static void main(String[] args) {
        Random r1 = new Random(4, 5);

        System.out.println(r1.x + " , " + r1.y);

        addTen(r1);

        System.out.println(r1.x + " , " + r1.y);
    }

    static void addTen(Random r) {
        r.x = r.x + 10;
        r.y = r.y + 10;
    }
}

class Random {
    int x;
    int y;

    Random(int x, int y) {
        this.x = x;
        this.y = y;
    }
}