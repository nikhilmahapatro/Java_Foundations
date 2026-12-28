public class J017_MultiDArray {
    public static void main(String[] args) {

        int[][] marks = new int[3][3];
        marks[0][0] = 23;
        marks[0][1] = 25;
        marks[0][2] = 45;

        marks[1][0] = 34;
        marks[1][1] = 11;
        marks[1][2] = 90;

        marks[2][0] = 56;
        marks[2][1] = 23;
        marks[2][2] = 78;

        for (int row = 0; row < marks.length; row++) {
            for (int col = 0; col < marks[row].length; col++) {
                System.out.print(marks[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();


        // 2-D array
        int[][] arr2D = {
                {12, 14, 56},
                {34, 45, 67},
                {45, 67, 78}
        };

        for (int row = 0; row < arr2D.length; row++) {
            for (int col = 0; col < arr2D[row].length; col++) {
                System.out.print(arr2D[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();


        // Multi-Dimensional Array, each with different length
        int[][] Marks = new int[3][]; // rows = 3

        Marks[0] = new int[1];
        Marks[1] = new int[2];
        Marks[2] = new int[3];

        Marks[0][0] = 23;

        Marks[1][0] = 24;
        Marks[1][1] = 90;

        Marks[2][0] = 12;
        Marks[2][1] = 78;
        Marks[2][2] = 45;

        for (int row = 0; row < Marks.length; row++) {
            for (int col = 0; col < Marks[row].length; col++) {
                System.out.print(Marks[row][col] + " ");
            }
            System.out.println();
        }
    }
}
