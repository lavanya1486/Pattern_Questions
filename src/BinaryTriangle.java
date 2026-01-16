public class BinaryTriangle {
    public static void main(String[] args) {
        int rows = 5;  // Matches the image height
        for (int n = 1; n <= rows; n++) {
            int start = n % 2;  // 1 for odd rows, 0 for even
            for (int j = 0; j < n; j++) {
                System.out.print(start);
                if (j < n - 1) System.out.print(" ");
                start = 1 - start;  // Flip 0<->1
            }
            System.out.println();
        }
    }
}

