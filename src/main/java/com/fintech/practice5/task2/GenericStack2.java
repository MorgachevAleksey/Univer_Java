package com.fintech.practice5.task2;

import java.util.ArrayList;

//И снова то же самое что и в третьем - здесь, во 2ом варианте - уже знакомое простое наследование + добавление своих методов
public class GenericStack2<E> extends ArrayList<E>{
    //Тут все проще - унаследовались от ArrayList, инста получили его методы и вот внизу допишем свои (те же что и в первом стеке)
    public int getSize(){
        return size();
    }
    public E peek(){
        return get(getSize() - 1);
    }
    public void push(E element){
        add(element);
    }
    public E pop(){
        return remove(getSize() - 1);
    }
    @Override
    public String toString(){
        return "стек: " + super.toString();
    }
}