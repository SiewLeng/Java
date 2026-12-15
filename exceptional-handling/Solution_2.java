import java.util.Scanner;

// https://www.hackerrank.com/challenges/java-exception-handling/problem?isFullScreen=true

class MyCalculator {
    long power(int n, int p) throws Exception {
        if (n < 0 || p < 0) {
            throw new Exception("n or p should not be negative.");
        } else if (n == 0 && p == 0) {
            throw new Exception("n and p should not be zero.");
        } else {
            return (long) Math.pow(n, p);
        }
    }
}

public class Solution_2 {

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in);) {
             while (sc.hasNextInt()) {
                int n = sc.nextInt();
                int p = sc.nextInt();
                try {
                    long r = new MyCalculator().power(n, p);
                    System.out.println(r);
                } catch (Exception e) {
                    System.out.println(e);
                } 
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
