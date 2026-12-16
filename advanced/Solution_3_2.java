// https://www.hackerrank.com/challenges/can-you-access/problem?isFullScreen=true

import java.util.Scanner;

public class Solution_3_2 {
    private class Inner {
        private class Private {
            private boolean powerof2(int num) {
                double d = num;
                if (d > 1) {
                    while ((d = (d/2)) >= 2) {
                    } 
                }
                return d == 1;
            }
        }
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int num = sc.nextInt();
            // need to create Solution_3_2 to access new Inner() 
            // since this method belongs to one instance of Solution_3_2
            Solution_3_2.Inner.Private o = new Solution_3_2().new Inner().new Private();
            if (o.powerof2(num)) System.out.println(num + " is power of 2");
            else System.out.println(num + " is not a power of 2");
            System.out.println("An instance of class: " + o.getClass().getCanonicalName() + " has been created");
        } catch (Exception e) {
        }
    }
    
}
