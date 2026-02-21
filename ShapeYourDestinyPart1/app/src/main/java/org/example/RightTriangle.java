package org.example;

public class RightTriangle extends Shape{
    private int Length;
    private int Width;

    public RightTriangle(int length, int width) {
        Length = length;
        Width = width;
    }

    @Override
    public void getArea() {
        double RightTriangleArea = .5 * (double)Length * (double)Width;
        System.out.printf("Area of your right triangle is: %.2f",RightTriangleArea);
    }

    @Override
    public void getPerimeter() {
        double RightTrianglePerimeter = (double)Length + (double)Width + Math.sqrt((Length * Length) + (Width * Width));
        System.out.printf("Perimeter of your Right Triangle is: %.2f",RightTrianglePerimeter);
    }
}
