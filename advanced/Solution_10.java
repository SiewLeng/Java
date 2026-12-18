// https://www.hackerrank.com/challenges/java-lambda-expressions/problem?isFullScreen=true

import java.util.Scanner;

@FunctionalInterface
interface PerformOperation {
    boolean test(int n);
}

public class Solution_10 {

    public static PerformOperation getOperation (int optionNumber) throws Exception {
        PerformOperation isOdd = (n) -> n%2 == 1;
        PerformOperation isPrime = (n) -> {
            if (n == 1) return false;
            int divisor = 2;
            while (divisor < n) {
                if (n % divisor == 0)
                    return false;
                divisor++;
            }
            return true;
        };
        PerformOperation isPalindrome = (n) -> {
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
                String result;
                switch (optionNumber) {
                    case 1:
                        result = test? "ODD": "EVEN";
                        break;
                    case 2:
                        result = test? "PRIME": "COMPOSITE";
                        break;
                    case 3:
                        result = test? "PALINDROME": "NON PALINDROME";
                        break;
                    default:
                        throw new Exception("Invalid number option");
                }
                System.out.println(result);
            }
        } catch (Exception e) {
        }
    }
    
}
