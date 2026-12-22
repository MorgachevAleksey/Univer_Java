package com.fintech.practice7.task2;

public class Main {
    public static void main(String[] args){
        Subject subject = new Subject();

        User alex = new User("Алексей");
        User anna = new User("Анна");

        subject.subscribe(alex);
        subject.subscribe(anna);

        subject.setState("Заказ принят");

        subject.unsubscribe(anna);

        subject.setState("Заказ отправлен");
    }
}
