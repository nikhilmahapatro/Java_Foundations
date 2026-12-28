public class J018_Functions {
    public static void main(String[] args) {
        // Functions in Java

        greet();

        sayHello("Rohit");

        System.out.println(getNumber());

        System.out.println(multiply(2, 4)); // 8

        return; // optional
    }

    // No Input & No Output
    static void greet() {
        System.out.println("Hello");
    }

    // Input & No Output
    static void sayHello(String name) { // Number of parameters can be anything
        System.out.println("Hello " + name);
    }

    // No Input & Output
    static int getNumber() {
        return 10;
    }

    // Input & Output
    static int multiply(int a, int b) {
        return (a * b);
    }
}