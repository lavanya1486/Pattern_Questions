import java.util.Scanner;
public class SymmetricVoidPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows (N): ");
        int N = sc.nextInt();
        sc.close();

        // Upper half of the pattern
        int initialSpaces = 0;
        for (int i = 0; i < N; i++) {
            // Print left stars
            for (int j = 0; j < N - i; j++) {
                System.out.print("*");
            }
            // Print middle spaces
            for (int j = 0; j < initialSpaces; j++) {
                System.out.print(" ");
            }
            // Print right stars
            for (int j = 0; j < N - i; j++) {
                System.out.print("*");
            }
            initialSpaces += 2; // Increase spaces by 2 for the next row
            System.out.println(); // Move to the next line
        }

        // Lower half of the pattern
        int spaces = 2 * N - 2;
        for (int i = 1; i <= N; i++) {
            // Print left stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            // Print middle spaces
            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }
            // Print right stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            spaces -= 2; // Decrease spaces by 2 for the next row
            System.out.println(); // Move to the next line
        }
    }
}
