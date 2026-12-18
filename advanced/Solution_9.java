// https://www.hackerrank.com/challenges/java-covariance/problem?isFullScreen=true

import java.util.Scanner;

//Complete the classes below
abstract class Flower {
    abstract String whatsYourName();
}

class Jasmine extends Flower {
    @Override
    public String whatsYourName() {
        return Jasmine.class.getCanonicalName();
    }
}

class Lily extends Flower {
    @Override
    public String whatsYourName() {
        return Lily.class.getCanonicalName();
    }
}

abstract class Region {
    abstract Flower yourNationalFlower();
}

class WestBengal extends Region {
    @Override
    public Flower yourNationalFlower() {
        return new Jasmine();
    }
}

class AndhraPradesh extends Region {
    @Override
    public Flower yourNationalFlower() {
        return new Lily();
    }
}

public class Solution_9 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String state = sc.next();
            Flower flower;
            switch(state) {
                case "WestBengal": {
                    flower = new WestBengal().yourNationalFlower();
                    break;
                }
                case "AndhraPradesh": {
                    flower = new AndhraPradesh().yourNationalFlower();
                    break;
                }
                default:
                    throw new Exception("Invalid");
            }
            System.out.println(flower.whatsYourName());
        } catch (Exception e) {
        }
    }

}