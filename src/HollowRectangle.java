public class HollowRectangle {
    public static void main(String[] args) {
        int rows = 6;
        int columns = 20;

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {
            // Inner loop for columns
            for (int j = 1; j <= columns; j++) {
                // Check if it's the border (first/last row or first/last column)
                if (i == 1 || i == rows || j == 1 || j == columns) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // Move to the next line after completing a row
            System.out.println();
        }
    }
}
