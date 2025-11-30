public class TAsk11 {

    // Print a row of n stars
    public static void printStars(int n) {
        if (n == 0) {
            System.out.println();
            return;
        }
        System.out.print("* ");
        printStars(n - 1);
    }

    // Print rows from 1 to max
    public static void printRows(int current, int max) {
        if (current > max) return;
        printStars(current);
        printRows(current + 1, max);
    }

    public static void main(String[] args) {
        printRows(1, 5);
    }
}
