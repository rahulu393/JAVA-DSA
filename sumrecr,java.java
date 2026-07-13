//sum of first n natural no
import java.util.*;
public class Recursion1 {
    public static void printSum(int i, int n, int sum) {
        if (i == n) {
            sum += i;
            System.out.println(sum);
            return;
        }
        sum += i;
        printSum(i + 1, n, sum);
    }
    public static void main(String args[]) {
        int n = 5;
        printSum(1, n, 0);
    }
}
       