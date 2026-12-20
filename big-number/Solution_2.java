// https://www.hackerrank.com/challenges/java-primality-test/problem?isFullScreen=true

import java.math.BigInteger;
import java.util.Scanner;

public class Solution_2 {

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String s = sc.next();
            boolean isPrime = new BigInteger(s).isProbablePrime(10);
            String r = isPrime ? "prime" : "not prime";
            System.out.println(r);
        } catch (Exception e) {
        }
    }
}
