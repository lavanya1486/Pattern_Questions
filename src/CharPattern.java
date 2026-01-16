public class CharPattern {
    public static void main(String[] args) {
        int n = 5;                 // A..E

        for (int i = n; i >= 1; i--) {
            // starting character for this row
            char ch = (char) ('A' + i - 1);

            // print from current char up to 'E'
            for (char c = ch; c <= 'A' + n - 1; c++) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
