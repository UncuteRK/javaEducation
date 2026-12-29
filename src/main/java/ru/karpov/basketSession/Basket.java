package ru.karpov.basketSession;

import java.util.ArrayList;
import java.util.List;

public class Basket {
    private List<Fruit> basket = new ArrayList<>();

    public void add(Fruit fruit) {
        basket.add(fruit);
    }

    public void add(Fruit ...fruit){
        for (Fruit f : fruit){
            basket.add(f);
        }
    }

    public int countOf(Class<? extends Fruit> type){
        int count = 0;
        for (Fruit fruit : basket){
            if(type.isInstance(fruit)) count++;
        }
        return count;
    }

    public int getTotalPrice(){
        int total = 0;
        for (Fruit f : basket){
            total += f.getPrice();
        }
        return total;
    }

    @Override
    public String toString(){
        return "В корзине: " +
                "\nЯблок: " +
                countOf(Apple.class) +
                "\nБананов: " +
                countOf(Banana.class) +
                "\nАпельсинов: " +
                countOf(Orange.class);
    }
}
