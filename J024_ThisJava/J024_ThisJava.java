public class J024_ThisJava {
    public static void main(String[] args) {
        Student s1 = new Student("Rohit", 28, 102, "IIT G");
        s1.print();
    }

    static class Student {
        String name;
        int age;
        int rollNo;
        String college;

        // Parameter names match field names, so 'this' tells Java which one belongs to the object (left) vs. the parameter (right)
        Student(String name, int age, int rollNo, String college) {
            this.name = name;
            this.age = age;
            this.rollNo = rollNo;
            this.college = college;
        }

        void print() {
            System.out.println(this.name + ", " + this.age + ", " + this.rollNo + ", " + this.college);
        }
    }
}