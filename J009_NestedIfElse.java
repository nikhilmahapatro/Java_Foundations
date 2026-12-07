public class J009_NestedIfElse {
    public static void main(String[] args) {
        int age = 20;
        boolean hasID = true;

        if (age >= 18) {
            // Nested if inside the outer if block
            if (hasID) {
                System.out.println("Entry allowed.");
            } else {
                System.out.println("Please show a valid ID.");
            }
        } else {
            System.out.println("Entry denied: must be 18 or older.");
        }
    }
}