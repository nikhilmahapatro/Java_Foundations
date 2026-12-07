public class J021_Recursion {
    public static void main(String[] args) {
        // Recursion: A function calling itself until it reaches a base case.

        // Example 1: Factorial (n! = n * (n - 1)!)
        int factNum = 5;
        System.out.println("Factorial of " + factNum + " is: " + factorial(factNum)); // 120

        // Example 2: Fibonacci (F(n) = F(n - 1) + F(n - 2))
        int fibTerms = 7;
        System.out.print("Fibonacci series up to " + fibTerms + " terms: ");
        for (int i = 0; i < fibTerms; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }

    // Example 1: Factorial
    static int factorial(int n) {
        // Base case: 0! and 1! are both 1 (stops the recursion)
        if (n <= 1) {
            return 1;
        }
        // Recursive case: n * factorial of (n - 1)
        return n * factorial(n - 1);
    }

    // Example 2: Fibonacci
    static int fibonacci(int n) {
        // Base cases: F(0) = 0, F(1) = 1
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // Recursive case: sum of the previous two Fibonacci numbers
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}