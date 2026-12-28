

//---------------------------------USER INPUT-----------------------------------//

import java.util.Scanner;

public class J001_UserInput {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number:");
        int num1 = sc.nextInt();

        System.out.print("Enter 2nd number:");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        System.out.println("The sum is " + sum);


        System.out.print("User Input:");
        boolean b1 = sc.hasNextInt();
        Scanner sc2 = new Scanner(System.in);
        System.out.println(b1);
    }
}
