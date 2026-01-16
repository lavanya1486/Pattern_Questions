import java.util.Scanner;
public class ButterflyPattern {
    public static void main(String[] args) {
        int n = 4; // Example input for the size of half the pattern

        // Upper half of the butterfly
        for (int i = 1; i <= n; i++) {
            // First set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in between
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // Second set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // Move to the next line
        }

        // Lower half of the butterfly (mirrored from the top)
        for (int i = n; i >= 1; i--) {
            // First set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in between
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // Second set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println(); // Move to the next line
        }
    }
}
