import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = input.nextInt();

        System.out.println("Pattern 1:");
        pattern1(n, 1);

        System.out.println("\nPattern 2:");
        pattern2(n, 1);

        System.out.println("\nPattern 3:");
        pattern3(n);
    }

    // Pattern 1: Increasing stars
    public static void pattern1(int n, int row) {
        if (row > n) return;
        printStars(row);
        System.out.println();
        pattern1(n, row + 1);
    }

    // Pattern 2: Increasing stars (same as pattern 1, separate method)
    public static void pattern2(int n, int row) {
        if (row > n) return;
        printStars(row);
        System.out.println();
        pattern2(n, row + 1);
    }

    // Pattern 3: Decreasing stars after n rows
    public static void pattern3(int n) {
        // Print increasing stars
        for (int i = 1; i <= n; i++) {
            printStars(i);
            System.out.println();
        }
        // Print decreasing stars
        for (int i = n; i >= 1; i--) {
            printStars(i);
            System.out.println();
        }
    }

    // Helper method to print stars recursively
    public static void printStars(int count) {
        if (count == 0) return;
        System.out.print("* ");
        printStars(count - 1);
    }
}
