public class J016_1DArrays {
    public static void main(String[] args) {
        int[] rollNums = new int[3];
        // int rollNums[] = new int[3]; (can also be declared in this format)


        // Manually defining an array.
        int[] nums = {1,2,3};
        for (int i = 0; i < 3; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();


        // Manually inserting values into the array.
        rollNums[0] = 101;
        rollNums[1] = 102;
        rollNums[2] = 103;

        System.out.println(rollNums[0]);
        System.out.println(rollNums[1]);
        System.out.println(rollNums[2]);
        System.out.println(rollNums.length);


        // Using FOR LOOP to insert values into the array.
        int x = 501;
        for (int i = 0; i < rollNums.length; i++) {
            rollNums[i] = x;
            x++;
        }

        for (int i = 0; i < rollNums.length; i++) {
            System.out.println(rollNums[i]);
        }
    }
}
