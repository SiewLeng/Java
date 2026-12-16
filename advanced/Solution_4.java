
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// https://www.hackerrank.com/challenges/prime-checker/problem?isFullScreen=true

class Prime {
    static boolean isPrime(int num) {
        if (num == 1) return false;
        int n = 2;
        while (n < num) {
            if (num % n == 0) {
                return false;
            }
            n++;
        }
        return true;
    }

    static void checkPrime(int...array) {
        String out = IntStream.of(array)
                .filter(Prime::isPrime)
                .mapToObj(Integer::toString)
                .collect(Collectors.joining(" "));
        System.out.println(out);
    }
}

public class Solution_4 {
    public static void main(String[] args) {
        try(BufferedReader in = new BufferedReader(new InputStreamReader(System.in))) {
            String s;
            int[] array = new int[5];
            for (int i = 0; i < 5; i++) {
                if ((s = in.readLine()) != null) 
                    array[i] = Integer.parseInt(s.trim());
            }
            for (int i = 0; i < 5; i++) {
                if (i == 3) continue; 
                Prime.checkPrime(Arrays.copyOfRange(array, 0, i + 1));
            }
        } catch (Exception e) {
        }
    }
    
}
