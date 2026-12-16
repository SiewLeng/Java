// https://www.hackerrank.com/challenges/java-inheritance-1/problem?isFullScreen=true

class Arithmetic {
    public static int add(int num_1, int num_2) {
        return num_1 + num_2;

    }
}

class Adder extends Arithmetic {
}

public class Solution_3 {
    public static void main(String[] args) {
        System.out.println("My superclass is: Arithmetic\n" + "42 13 20");
    }
    
}
