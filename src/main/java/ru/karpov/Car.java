package ru.karpov;

public class Car {
    String brand;
    String model;
    int speed;
    int year;

    void drive(){
        System.out.println("Wruuuuuum");
    }

    void calculate(int value){
        speed += value;
    }
}
