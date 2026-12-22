package com.fintech.practice5.task2;

import java.util.Scanner;

//Просто тестирующий стэки по условию класс
public class Test {
    public static void main(String[] args) {
        GenericStack1<String> stack1 = new GenericStack1<>();
        GenericStack2<String> stack2 = new GenericStack2<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите пять строк:");
        for (int i = 0; i < 5; i++){
            String line = scanner.nextLine();
            stack1.push(line);
            stack2.push(line);
        }

        System.out.println("Стек на массиве, в обратном порядке:");
        for (int i = 0; i < 5; i++){
            System.out.println(stack1.pop());
        }

        System.out.println("Стек через наследование, в обратном порядке:");
        for (int i = 0; i < 5; i++){
            System.out.println(stack2.pop());
        }

        scanner.close();
    }
}