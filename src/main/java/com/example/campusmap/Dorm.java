package com.example.campusmap;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;


public class Dorm {
    private String name;
    private double x, y;
    private int population;
    private Color color;


    private Rectangle rectangle;
    private Text nameText;
    private Text popText;
    private Circle centerDot;


    public Dorm(String name, double x, double y, int population, Color color) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.population = population;
        this.color = color;
    }


    public String getName() {
        return name;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getPopulation() {
        return population;
    }

    public Color getColor() {
        return color;
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public Text getNameText() {
        return nameText;
    }

    public Text getPopText() {
        return popText;
    }

    public Circle getCenterDot() {
        return centerDot;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setPopulation(int population) {
        if (population > 0) {
            this.population = population;
        }
    }

    public void setColor(Color color) {
        this.color = color;
    }


    public void setVisualElements(Rectangle rectangle, Text nameText, Text popText, Circle centerDot) {
        this.rectangle = rectangle;
        this.nameText = nameText;
        this.popText = popText;
        this.centerDot = centerDot;
    }


    public double distanceTo(Dorm other) {
        double deltaX = this.x - other.x;
        double deltaY = this.y - other.y;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }


    public double distanceToPoint(double pointX, double pointY) {
        double deltaX = this.x - pointX;
        double deltaY = this.y - pointY;
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    @Override
    public String toString() {
        return String.format("Dorm{name='%s', x=%.1f, y=%.1f, population=%d}",
                name, x, y, population);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Dorm dorm = (Dorm) obj;
        return name != null ? name.equals(dorm.name) : dorm.name == null;
    }

    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
}
