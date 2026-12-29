package ru.karpov;

public class BankAccount {
    private int balance;

    public void deposit(int amount){
        if (amount < 0) throw new IllegalArgumentException(
                "Сумма должна быть положительной!"
        );
        balance += amount;
    }

    public void withdraw(int amount){
        if (amount < 0) throw new IllegalArgumentException(
                "Сумма должна быть положительной!"
        );
        if (amount > balance) throw new IllegalArgumentException(
                "Недостаточно средств!"
        );
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }

    @Override
    public String toString(){
        return "Balance: " + balance;
    }
}
