public class J019_MethodOverloading {
    public static void main(String[] args) {
        // METHOD OVERLOADING
              /* - It is a feature that allows a class to have multiple methods with the same name,
                   provided their parameter lists are different.
                 - It is a form of compile-time polymorphism, meaning the Java compiler decides
                   which version of the method to execute based on the arguments passed when the method is called.
               */

        int x = sum(2, 3);
        System.out.println(x);

        int y = sum(5, 6);
        System.out.println(y);

        int z = sum(3, 5, 6); // 14
        System.out.println(z);

        greet("Aditya", 28);
        greet(28, "Rohit");

        fun();
    }

    static int sum(int a, int b) {
        return (a + b);
    }

    static int sum(int a, int b, int c) { // different no. of parameters
        return (a + b + c);
    }

    static void greet(String name, int age) {
        System.out.println("Hi " + name + ". Your age is " + age);
    }

    static void greet(int age, String name) { // ordering of parameters
        System.out.println("Hi " + name + ". Your age is " + age);
    }

    static void fun() {
        System.out.println("Hello");
    }

    static int fun2() {
        System.out.println("Hello");
        return 5;
    }



}