package com.fintech.practice5.task1;

//Просто базовый класс круга с одним полем, гетером, сетером и конструктором
public class Circle {
    private Integer radius;

    public void setRadius(Integer radius) {
        this.radius = radius;
    }

    public Integer getRadius() {
        return radius;
    }

    public Circle(Integer radius){
        this.radius = radius;
    }
}
