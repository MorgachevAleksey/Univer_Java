package com.fintech.practice7.task1;

import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Square extends Figure {
    private int side;

    public Square(int side, DrawAPI drawAPI){
        super(drawAPI);
        this.side = side;
    }

    @Override
    public void draw(Graphics2D g, int x, int y){
        drawAPI.draw(g, new Rectangle(x, y, side, side));
    }
}
