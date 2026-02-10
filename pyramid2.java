public class pyramid2 {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 0; i < rows; i++) {
            for (int space = 0; space < i; space++) {
                System.out.print(" ");
            }

            for (int star = rows; star > i; star--) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
