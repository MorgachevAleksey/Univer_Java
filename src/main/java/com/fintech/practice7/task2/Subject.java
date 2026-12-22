package com.fintech.practice7.task2;

import java.util.ArrayList;
import java.util.Objects;

public class Subject {
    private ArrayList<Observer> observers = new ArrayList<>();
    private String state;

    public void subscribe(Observer observer){
        if (!observers.contains(observer)){
            observers.add(observer);
        }
    }

    public void unsubscribe(Observer observer){
        observers.remove(observer);
    }

    public void setState(String state){
        if (Objects.equals(this.state, state)){
            return;
        }

        this.state = state;

        for (Observer observer : observers){
            observer.update(state);
        }
    }
}
