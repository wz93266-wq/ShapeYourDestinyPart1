package org.example;

public class Rectangle extends Shape
{
    private int Width;
    private int Length;
    
    public Rectangle(int width, int length) {
        Width = width;
        Length = length;
    }

    @Override
    public void getArea() {
        int rectangleArea = Length * Width;
        System.out.printf("Area of your rectangle is " + rectangleArea);
    }

    @Override
    public void getPerimeter() {
        int rectanglePerimeter = 2 * (Length + Width);
        System.out.println("Perimeter of your rectangle is " + rectanglePerimeter);
    }
}
