package com.fintech.practice6.task1;

public class Test {
    public static void main(String[] args){
        StackOnQueue stack = new StackOnQueue();

        stack.push(10);
        stack.push(20);

        System.out.println("Вершина: " + stack.top());
        System.out.println("Удалённый элемент: " + stack.pop());
        System.out.println("Стек пуст? " + stack.empty());
        System.out.println(stack);
    }
}
