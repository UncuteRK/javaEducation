package ru.karpov.basketSession;

public abstract class Fruit {
    private String name;
    private int price;

    public Fruit(String name, int price){
        this.name = name;
        if (price < 0) throw new IllegalArgumentException(
                "Цена должна быть положительной!"
        );
        this.price = price;
    }

    public int getPrice(){
        return price;
    }

    public String getName() {
        return name;
    }
}
