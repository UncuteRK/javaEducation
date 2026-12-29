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

    protected boolean removeOne(Class<? extends Fruit> type){
        for(Fruit fruit : basket) {
            if (type.isInstance(fruit)){
                basket.remove(fruit);
                return true;
            }
        }
        return false;
    }

    public void removeOneTest(Class<? extends Fruit> type){
        if (removeOne(type)){
            System.out.println("Позиция удалена");
        }
        else{
            System.out.println("Товара уже нет");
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
