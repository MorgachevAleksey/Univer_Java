package com.fintech.practice5.task3;

import java.util.ArrayList;

//Наследование (никакой магии прочто наследуемся от ArrayList  добавляем свои методы (делаем то же самое что и в первом классе - функционал ArrayList + свои методы, но просто другим способом))
//is - a
public class MyStack2 extends ArrayList<Object> {
    //Захапали методы АррайЛиста наследованием, ниже прописали свои - готово: в одном классе и методы аррайлиста и наши
    public int getSize(){
        return size();
    }
    public Object peek(){
        return get(getSize() - 1);
    }
    public Object pop(){
        return remove(getSize() - 1);
    }
    public void push(Object element){
        add(element);
    }
}
