// https://www.hackerrank.com/challenges/java-exception-handling-try-catch/problem?isFullScreen=true

import java.util.InputMismatchException;
import java.util.Scanner;

public class Solution_1 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int r = x / y;
            System.out.println(r);
        } catch (InputMismatchException | ArithmeticException e) {
            if (e instanceof InputMismatchException) {
                System.out.println("java.util.InputMismatchException");
            } else {
                System.out.println("java.lang.ArithmeticException: / by zero");
            }
        }
    }
}