package com.fintech.practice6.task1;

import java.util.EmptyStackException;
import java.util.LinkedList;
import java.util.Queue;

public class StackOnQueue {
    private Queue<Integer> queue = new LinkedList<>();

    public void push(int x){
        int size = queue.size();
        queue.offer(x);

        for (int i = 0; i < size; i++){
            queue.offer(queue.poll());
        }
    }

    public int top(){
        if (empty()){
            throw new EmptyStackException();
        }

        return queue.peek();
    }

    public int pop(){
        int x = top();
        queue.poll();
        return x;
    }

    public boolean empty(){
        return queue.isEmpty();
    }

    @Override
    public String toString(){
        String text = "стек: ";
        int size = queue.size();

        for (int i = 0; i < size; i++){
            int x = queue.poll();
            text = text + x + " ";
            queue.offer(x);
        }

        return text;
    }
}
