// https://www.hackerrank.com/challenges/java-iterator/problem?isFullScreen=true

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Solution_8 {

    public static void printString(List<Object> array) {
        ListIterator<Object> it = array.listIterator();
        // null => 42 => 10 => ### => Hello => Java => null
        while (it.hasNext()) {
            Object element = it.next();
            if (element instanceof String) {
                // before calling next, cursor at 10 => ###
                // it.next() = ###, curror moves to ### => Hello
                break;
            }
        }
        // curror start at ### => Hello
        while (it.hasNext()) {
            String element = (String) it.next();
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        List<Object> array = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            array.add(sc.nextInt());
        }
        array.add("###");
        for (int i = 0; i < n; i++) {
            array.add(sc.next());
        }
        printString(array);
    }
    
}
