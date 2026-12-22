package com.fintech.practice5.task3;

import com.fintech.practice5.task1.Circle;
import java.util.ArrayList;

//Композиция
//has - a
public class MyStack1 {
    //Эта строчка, собстевнно и есть вся "композиция" - вместо наследования мы создаем просто внутри обьект ArrayList как поле нашего класса и юзаем его встроенные методы (+ методы которые пропишем в этот класс) ((рабство))
    private ArrayList<Object> list = new ArrayList<>();

    //Ну а здесь прописываем те методы которые хотим реализовать вдовесок к тем, которые уже есть в ArrayList, все тебе знакомы по предыдущим реализациям стека
    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int getSize(){
        return list.size();
    }
    public Object peek(){
        return list.get(getSize() - 1);
    }
    public Object pop(){
        return list.remove(getSize() - 1);
    }
    public void push(Object element){
        list.add(element);
    }

    //Глубокая копия поля списка
    @Override
    public MyStack1 clone(){
        MyStack1 copy = new MyStack1();

        for (Object x : list){
            if (x instanceof Circle){
                Circle circle = (Circle) x;
                copy.push(new Circle(circle.getRadius()));
            } else if (x == null || x instanceof String || x instanceof Integer){
                copy.push(x);
            } else {
                throw new UnsupportedOperationException("Неизвестный тип элемента");
            }
        }

        return copy;
    }
}
