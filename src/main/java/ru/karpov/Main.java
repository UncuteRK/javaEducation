package ru.karpov;
import ru.karpov.basketSession.*;
import ru.karpov.generics.*;
import java.util.*;
import java.util.function.Predicate;

import static ru.karpov.generics.Utils.printList;
import ru.karpov.funcInterfaces.*;

public class Main {
    public static void main(String[] args){

        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 52, 67);
        List<Integer> evenNums = nums.stream()
                .filter(number -> number%2!=0)
                .map(n -> n*10)
                .toList();

        for (Integer el : evenNums){
            System.out.println(el);
        }
        

        TreeSet<String> names = new TreeSet<>();
        names.add("Sandrone");
        names.add("Chihiro");
        names.add("Mitsumi");
        names.add("Mitsumi");
        names.add("Chihiro");

        System.out.println(names);


        Map<String, Integer> animals = new HashMap<>();
        animals.put("Tiger", 25);
        animals.put("Elephant", 52);
        animals.put("Lion", 67);
        System.out.println();

        Map<Integer, String> students = new TreeMap<>();
        students.put(13, "Timur Mustikaif");
        students.put(16, "Michael ArchLinux");
        students.put(5267, "Sabinkins-Krutishkins");
        students.put(24, "Artemio Carpa");
        students.put(1, "Ulyana Mendeleeva");
        students.put(5, "Nikita SkiRiders");
        students.put(19, "Lisavetik");

        System.out.println(students);
        /*

        List<String> data = List.of(
                "Mitsumi",
                "Hi",
                "Love",
                "Chihiro",
                "Yudzu"
        );

        List<String> result = data.stream()
                .filter(text -> text.length()>4)
                .map(String::toUpperCase)
                .toList();

        for(String el : result){
            System.out.println(el);
        }

        Greeting greeting1  = new FriendlyGreeting();
        greeting1.greet("Kitten");
        Greeting greet = name -> {
            System.out.println("ЙОУ, " + name);
        };

        greet.greet("Толя");

        Predicate<Integer> isAdult = age -> age <= 18;
        System.out.println(isAdult.test(16));
        Predicate<String> isMarina = name -> name.equals("Marina");
        System.out.println(isMarina.test("Marina"));

        List<String> stNames = List.of("Woody", "Buzz", "Bo Peep");
        List<Integer> numbers = List.of(1,2,3,4,5);
        printList(numbers);
        NumberBox<Double> fl = new NumberBox<>(12.3);
        System.out.println(fl.getValue());


        Box<String> luck = new Box<>("Good Luck!");
        System.out.println(luck.getValue());

        Box<Integer> val = new Box<>(52);
        System.out.println(val.getValue());

        Basket basket = new Basket();
        basket.add(new Apple(), new Banana(), new Orange());
        basket.removeOneTest(Banana.class);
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
