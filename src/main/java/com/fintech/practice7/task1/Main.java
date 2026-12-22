package com.fintech.practice7.task1;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedImage image = new BufferedImage(220, 220, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 220, 220);

        DrawAPI red = new RedDraw();
        DrawAPI green = new GreenDraw();

        Circle circle1 = new Circle(40, red);
        Circle circle2 = new Circle(40, green);
        Square square1 = new Square(80, red);
        Square square2 = new Square(80, green);

        circle1.draw(g, 20, 20);
        circle2.draw(g, 120, 20);
        square1.draw(g, 20, 120);
        square2.draw(g, 120, 120);

        g.dispose();

        File file = new File("figures.png");
        ImageIO.write(image, "png", file);

        System.out.println(file.getAbsolutePath());
    }
}
