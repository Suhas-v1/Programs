package hackerExample;

import java.util.Scanner;

public class Hack {

    // Method to calculate 2^c
    static int powerindex(int c) {
        int res = 1; // Start with 1 (2^0 = 1)
        for (int j = 0; j < c; j++) { // Loop for c iterations
            res *= 2; // Multiply by 2 in each iteration
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        for (int i = 0; i < 1; i++) { // Outer loop (currently hardcoded to run once)
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int ans = a; // Initialize `ans` to `a` because it accumulates
            for (int m = 0; m < n; m++) {
                int term = b * powerindex(m); // Compute b * 2^m
                ans += term; // Add the term to the cumulative `ans`
                System.out.print(ans + " "); // Print the current value of `ans`
            }
            System.out.println(); // New line after the series
        }

        in.close(); // Close the scanner
    }
}