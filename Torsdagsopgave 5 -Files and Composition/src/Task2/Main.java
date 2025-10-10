package Task2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Instancen af Cafe klassen
        Cafe cafe = new Cafe();
        cafe.loadMenuData();

        ArrayList<String> menu = cafe.getCoffeeMenu(); //

        for (String coffee : menu) {
        System.out.println(coffee);

        }
    }
}
