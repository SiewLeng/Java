// https://www.hackerrank.com/challenges/simple-addition-varargs/problem?isFullScreen=true

import java.util.Scanner;

class Add {
    static void add(int... array) {
        int sum = array[0];
        String s = String.valueOf(sum);
        for (int i = 1; i < array.length; i++) {
            s = s + "+" + array[i];
            sum += array[i];
            if (i != 3) {
                System.out.println(s + "=" + sum);
            }
        }
    }
}

public class Solution_1 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[] array = new int[6];
            for (int i = 0; i < array.length; i++) {
                array[i] = sc.nextInt();
            }
            Add.add(array);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}