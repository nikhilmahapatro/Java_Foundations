public class J010_NestedSwitch {
    public static void main(String[] args) {
        String department = "CSE";
        int year = 2;

        switch (department) {
            case "CSE":
                System.out.println("Computer Science Department");
                // Nested switch inside the "CSE" case
                switch (year) {
                    case 1:
                        System.out.println("Subject: Intro to Java");
                        break;
                    case 2:
                        System.out.println("Subject: Data Structures");
                        break;
                    default:
                        System.out.println("Subject: Electives");
                }
                break;

            case "ECE":
                System.out.println("Electronics Department");
                break;

            default:
                System.out.println("Unknown Department");
        }
    }
}