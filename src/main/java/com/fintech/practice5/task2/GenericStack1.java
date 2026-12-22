package com.fintech.practice5.task2;

import java.util.Arrays;

//Опять же - все то что подробнее описал в следующей задаче - здесь, в 1ом, композиция - засовываем обьект типа массива в поле класса и нагло используем его внтренние методы + те методы которые прописываем сами
//Нюанс композиции только в том что методы придется вызвать через поле (у нас arr) object1GenericStack1.arr.length - метод длины мы не прописывали но он у нас появился вместе с полем arr
public class GenericStack1<E> {
    //Написал бы private E[] arr = new E[2] если бы в джаве так можно было - но нельзя, поэтому танцы с приведением
    //Это поле и есть реализация композиции - здесь у нас просто массивчик с дженериком
    //Дженерик при создании позволит сделать и Integer[], и String[] (а вот int[] нельзя т.к. примитив int не Object) - все что захотим, вся суть дженерика ограничить последующие элементы, если грубо: создали String[] и все, теперь туда можно класть только строки, другие типы дженерик не пропустит
    @SuppressWarnings("unchecked")
    private E[] arr = (E[]) new Object[2];

    //Ну а тут уже те методы которые прописываем сами в довесок к тем что есть у массива (ну и поле size - оно нужно для некоторых методов)
    private int size;

    //Узнать размер
    public int getSize(){
        return size;
    }
    //Вернуть (просто посмотреть) последний (самый верхний) элемент
    public E peek(){
        return arr[size - 1];
    }
    //Добавить в конец (на самый верх) элемент
    public void push(E e){
        if (size == arr.length){
            arr = Arrays.copyOf(arr, arr.length * 2);
        }

        arr[size] = e;
        size++;
    }
    //Удалить и вернуть последний (верхний элемент)
    public E pop(){
        E element = peek();
        size--;
        arr[size] = null;
        return element;
    }
    //Проверить пустой ли стек
    public boolean isEmpty(){
        return size == 0;
    }
    //По заданию просят - просто красивый вывод информации о стеке
    @Override
    public String toString(){
        String text = "стек: ";

        for (int i = 0; i < size; i++){
            text = text + arr[i] + " ";
        }

        return text;
    }
}