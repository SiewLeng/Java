// https://www.hackerrank.com/challenges/java-bigdecimal/problem?isFullScreen=true

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Scanner;

class Element implements Comparable<Element> {
    private final int order;
    private final String value;

    public Element(String value, int order) {
        this.value = value;
        this.order = order;
    }
    
    @Override
    public int compareTo(Element e) {
        int compareValue = new BigDecimal(this.value).compareTo(new BigDecimal(e.value));
        if (compareValue != 0) {
            return -compareValue;
        }
        return Integer.compare(this.order, e.order);
    }

    public String getValue() {
        return this.value;
    }
}

public class Solution_1 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int testCases = sc.nextInt();
            Element[] array = new Element[testCases];
            for (int i = 0; i < testCases; i++) {
                array[i] = new Element(sc.next(), i);
            }
            Arrays.sort(array);
            for (Element e: array) {
                System.out.println(e.getValue());
            }
        } catch (Exception e) {
        }
    }
}