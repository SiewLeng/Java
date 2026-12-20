// https://www.hackerrank.com/challenges/java-biginteger/problem?isFullScreen=true

import java.math.BigInteger;
import java.util.Scanner;

public class Solution_3 {

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            BigInteger a = new BigInteger(sc.next());
            BigInteger b = new BigInteger(sc.next());
            BigInteger add = a.add(b);
            BigInteger multiply = a.multiply(b);
            System.out.println(add);
            System.out.println(multiply);
        } catch (Exception e) {
        }
        
    }
    
}
