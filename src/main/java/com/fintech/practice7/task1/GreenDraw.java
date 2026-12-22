package com.fintech.practice7.task1;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;

public class GreenDraw implements DrawAPI {
    @Override
    public void draw(Graphics2D g, Shape shape){
        g.setColor(Color.GREEN);
        g.fill(shape);
    }
}
