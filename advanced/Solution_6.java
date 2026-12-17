// https://www.hackerrank.com/challenges/java-singleton/problem?isFullScreen=true

import java.util.Scanner;

class Singleton {
    public String str;
    private static Singleton instance;
    
    private Singleton() {};

    public static Singleton gSingleInstance() {
        synchronized(Singleton.class) {
            if (instance == null) {
                instance = new Singleton();
            }
            return instance;
        }
    }
}

public class Solution_6 {

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
            Singleton s1 = Singleton.gSingleInstance();
            Singleton s2 = Singleton.gSingleInstance();
            s1.str = str;
            System.out.println("Hello I am a singleton! Let me say " + s2.str + " to you");
        } catch (Exception e) {
        }
    } 
}
