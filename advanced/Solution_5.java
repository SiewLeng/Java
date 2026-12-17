// https://www.hackerrank.com/challenges/java-factory/problem?isFullScreen=true

import java.util.Scanner;

interface Food {
    String getType();
    String getFoodCategory();
}

class Pizza implements Food {
    @Override
    public String getType() {
        return Pizza.class.getCanonicalName();
    }
    
    @Override
    public String getFoodCategory() {
        return "Fast Food";
    }
}

class Cake implements Food {
    @Override
    public String getType() {
        return Cake.class.getCanonicalName();
    }
    
    @Override
    public String getFoodCategory() {
        return "Dessert";
    }
}

class FoodFactory {
    Food getFood(String s) throws Exception {
        if (s.compareTo("cake")== 0) return new Cake();
        else if (s.compareTo("pizza")== 0) return new Pizza();
        else throw new Exception("invalid input");
    }
}

public class Solution_5 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String input = sc.next();
            FoodFactory foodFactory = new FoodFactory();
            Food food = foodFactory.getFood(input);
            System.out.println("The factory returned class " + food.getType());
            System.out.println("Someone ordered a " + food.getFoodCategory() + "!");
        } catch (Exception e) {
        }
    }
}
