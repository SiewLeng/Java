// https://www.hackerrank.com/challenges/java-inheritance-1/problem?isFullScreen=true

class Animal{
    void walk(){
        System.out.println("I am walking");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("I am flying");
    }

    void sing() {
        System.out.println("I am singing");
    }
}

public class Solution_2 {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Bird bird = new Bird();
        bird.walk();
        bird.fly();
        bird.sing();
    }
}
