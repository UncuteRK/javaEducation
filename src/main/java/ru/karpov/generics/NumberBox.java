package ru.karpov.generics;

public class NumberBox <T extends Number>{
    private T value;

    public NumberBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
