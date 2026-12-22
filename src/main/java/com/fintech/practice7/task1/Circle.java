package com.fintech.practice7.task1;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class Circle extends Figure {
    private int radius;

    public Circle(int radius, DrawAPI drawAPI){
        super(drawAPI);
        this.radius = radius;
    }

    @Override
    public void draw(Graphics2D g, int x, int y){
        int d = radius * 2;
        drawAPI.draw(g, new Ellipse2D.Double(x, y, d, d));
    }
}
