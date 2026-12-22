package com.fintech.practice7.task1;

import java.awt.Graphics2D;

public abstract class Figure {
    protected DrawAPI drawAPI;

    public Figure(DrawAPI drawAPI){
        this.drawAPI = drawAPI;
    }

    public abstract void draw(Graphics2D g, int x, int y);
}
