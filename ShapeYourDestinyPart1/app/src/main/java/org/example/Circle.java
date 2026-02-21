package org.example;

public class Circle extends Shape{
    private int Radius;
    public Circle(int radius) {
        Radius = radius;
    }

    @Override
    public void getArea() {
        double circleArea = Math.PI * Radius * Radius;
        System.out.printf("Area of your circle is : %.2f",circleArea);
    }

    @Override
    public void getPerimeter() {
        double circlePerimeter = 2 * Math.PI * Radius;
        System.out.printf("Circumference of your circle is: %.2f",circlePerimeter);
    }
}
