public class PatternBinary {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            int bit = (i % 2 == 1) ? 1 : 0;
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print(bit);
                bit = 1 - bit;
            }
            System.out.println();
        }
    }
}
