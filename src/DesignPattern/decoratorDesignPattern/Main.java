package DesignPattern.decoratorDesignPattern;

import DesignPattern.decoratorDesignPattern.pizza.FarmHousePizza;
import DesignPattern.decoratorDesignPattern.pizza.MargheritaPizza;
import DesignPattern.decoratorDesignPattern.pizza.Pizza;
import DesignPattern.decoratorDesignPattern.toping.Cheeze;
import DesignPattern.decoratorDesignPattern.toping.Onion;

public class Main {
    public static void main(String[] args) {
        Pizza farmhousePizza = new FarmHousePizza();
        Pizza farmhousePizzaPlusOnion = new Onion(farmhousePizza);
        Pizza farmhousePizzaPlusOnionPlusCheeze = new Cheeze(farmhousePizzaPlusOnion);

        System.out.print(
                "Pizza : "
        );
        farmhousePizzaPlusOnionPlusCheeze.getDesc();
        System.out.println();
        System.out.print(
                "Price : "
        );
        System.out.println(farmhousePizzaPlusOnionPlusCheeze.getPrize());
    }
}
