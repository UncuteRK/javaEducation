package ru.karpov;
import ru.karpov.basketSession.*;

public class Main {
    public static void main(String[] args){

        Basket basket = new Basket();
        basket.add(new Banana());
        basket.add(new Banana());
        basket.add(new Banana());
        basket.add(new Apple());
        basket.add(new Apple());
        basket.add(new Apple(), new Banana(), new Orange());

        System.out.println(basket.getTotalPrice());

        BankAccount account1 = new BankAccount();
        account1.deposit(30000);
        account1.withdraw(20000);
        int balance = account1.getBalance();

        System.out.println(account1);
        String a = new String("Lala");
        String b = new String("Lala");
        System.out.println(a == b);
        System.out.println(a.equals(b));

        /*
        Car car1 = new Car();
        car1.brand = "BMV";
        car1.model = "M5";
        car1.speed = 50;
        car1.year = 2024;


        System.out.println(car1.speed);
        car1.drive();
        car1.calculate(25);
        System.out.println(car1.speed);

        System.out.println(car1.brand);
         */
    }
}
