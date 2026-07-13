public class Recursion1 {

    public static void printNumb(long n) {
        if (n == 600000000) {
            return;   // Base case
        }

        System.out.println(n); // Print current number
        printNumb(n +1);      // Recursive call
    }

    public static void main(String args[]) {
        long n = 1;
        printNumb(n);
    }
}