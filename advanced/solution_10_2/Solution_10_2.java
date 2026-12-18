// https://www.hackerrank.com/challenges/java-lambda-expressions/problem?isFullScreen=true
package solution_10_2;

import java.util.Scanner;

@FunctionalInterface
interface PerformOperation {
    boolean test(int n);
}

class isOdd implements PerformOperation {
    @Override
    public boolean test(int n) {
        return n%2 == 1;
    }
}

class isPrime implements PerformOperation {
    @Override
    public boolean test(int n) {
        if (n == 1) return false;
        int divisor = 2;
        while (divisor < n) {
            if (n % divisor == 0)
                return false;
            divisor++;
        }
        return true;
    };
}

class isPalindrome implements PerformOperation {
    @Override
    public boolean test(int n) {
        String s = String.valueOf(n);
        // length = 6, i = 0, 1, 2
        // length = 7, i = 0, 1, 2, 3
        int endIndex = s.length() % 2 == 0 ? s.length() / 2 : (s.length() - 1)/ 2;
        for (int i = 0; i < endIndex; i++) {
            if (s.charAt(i) != (s.charAt( s.length() - 1 - i))) {
                return false;
            }
        }
        return true;
    };
}

public class Solution_10_2 {

    public static PerformOperation getOperation (int optionNumber) throws Exception {
        PerformOperation isOdd = new isOdd();
        PerformOperation isPrime = new isPrime();
        PerformOperation isPalindrome = new isPalindrome();

        PerformOperation operation = switch(optionNumber) {
            case 1 -> isOdd;
            case 2 -> isPrime;
            case 3 -> isPalindrome;
            default -> throw new Exception("Invalid number option");
        };
        return operation;
    }
    
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int testCasesNumber = sc.nextInt();
            for (int i = 0; i < testCasesNumber; i++) {
                int optionNumber = sc.nextInt();
                int n = sc.nextInt();
                boolean test = getOperation(optionNumber).test(n);
                String result = switch (optionNumber) {
                    case 1 -> test? "ODD": "EVEN";
                    case 2 -> test? "PRIME": "COMPOSITE";
                    case 3 -> test? "PALINDROME": "NOT PALINDROME";
                    default -> throw new Exception("Invalid number option");
                };
                System.out.println(result);
            }
        } catch (Exception e) {
        }
    }
    
}
