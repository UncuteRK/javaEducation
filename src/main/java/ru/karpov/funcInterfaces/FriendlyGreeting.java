package ru.karpov.funcInterfaces;

public class FriendlyGreeting implements Greeting{

    @Override
    public void greet(String name){
        System.out.println("Привет, " + name);
    }
}
