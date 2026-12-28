
public class J015_Labels {
    public static void main(String[] args) {

        // LABELS
        outer:
        for (int i = 1; i <= 4; i++) {

            for (int j = 1; j <= 4; j++) {

                if (j == 3) {
                    continue outer;
                }

                System.out.println(i + " " + j);
            }
        }
    }
}
