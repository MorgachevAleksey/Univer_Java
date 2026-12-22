package com.fintech.practice7.task2;

public class User implements Observer {
    private String name;

    public User(String name){
        this.name = name;
    }

    @Override
    public void update(String state){
        System.out.println(name + " — " + state);
    }
}
