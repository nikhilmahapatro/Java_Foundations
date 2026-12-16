public class J027_ConstructorChaining2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Aditya");
        Student s3 = new Student("Rohit", 28);
        Student s4 = new Student("Rohan", 30, 103);
        Student s5 = new Student("Subham", 31, 104, "IIT Bombay");

        s1.markAttendance();
        s2.markAttendance();
        s3.markAttendance();
        s4.markAttendance();
        s5.markAttendance();
    }

    static class Student {
        String name;
        int age;
        int rollNumber;
        String college;

        Student() {
            this("Unknown");
            System.out.println("I am 1st constructor");
        }

        Student(String name) {
            this(name, 0);
            System.out.println("I am 2nd constructor");
        }

        Student(String name, int age) {
            this(name, age, 0);
            System.out.println("I am 3rd constructor");
        }

        Student(String name, int age, int rollNumber) {
            this(name, age, rollNumber, "Unknown");
            System.out.println("I am 4th constructor");
        }

        Student(String name, int age, int rollNumber, String college) {
            this.name = name;
            this.age = age;
            this.rollNumber = rollNumber;
            this.college = college;
            System.out.println("I am 5th constructor");
        }

        void markAttendance() {
            System.out.println("Attendance marked for student " + name + " " + age + " " + rollNumber + " " + college);
        }
    }
}