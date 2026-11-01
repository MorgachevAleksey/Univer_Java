package com.fintech.practice5.task3;

import java.util.Scanner;

//клиент класса MyStack по условию - тестирующий класс
public class Main {
    public static void main(String[] args) {
        MyStack1 stack1 = new MyStack1();
        MyStack2 stack2 = new MyStack2();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите пять строчек:");

        for (int i = 0; i < 5; i++) {
            String line = scanner.nextLine();
            stack1.push(line);
            stack2.push(line);
        }

        MyStack1 copy = stack1.clone();

        System.out.println("Композиция, обратный:");
        for (int i = 0; i < 5; i++) {
            System.out.println(stack1.pop());
        }

        System.out.println("Наследование, обратный:");
        for (int i = 0; i < 5; i++) {
            System.out.println(stack2.pop());
        }

        System.out.println("Размер исходного стека: " + stack1.getSize());
        System.out.println("Размер копии: " + copy.getSize());

        scanner.close();
    }
}
