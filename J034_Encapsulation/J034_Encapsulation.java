
// ENCAPSULATION

public class J034_Encapsulation {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();

        ba.deposit(500);
        System.out.println(ba.getBalance());

        ba.withdraw(800);
        System.out.println(ba.getBalance());
    }

    static class BankAccount {
        private double balance = 100000.00;

        public void deposit(int amount) {
            balance += amount;
        }

        public void withdraw(int amount) {
            balance -= amount;
        }

        public double getBalance() {
            return balance;
        }
    }

    static class Student {
        private String name;
        private int rollNumber;
        private int age;
        private String college;

        Student(String name, int rollNumber, int age, String college) {
            this.name = name;
            this.age = age;
            this.rollNumber = rollNumber;
            this.college = college;
        }

        // getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCollege() {
            return college;
        }

        public void setCollege(String college) {
            // Validations
            this.college = college;
        }
    }
}