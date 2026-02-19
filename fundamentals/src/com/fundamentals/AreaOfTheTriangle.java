package com.fundamentals;

public class AreaOfTheTriangle {

    float b;
    float h;
    float area;

    float calculate() {
        area = (b * h) / 2;
        return area;
    }

    public static void main(String[] args) {

        AreaOfTheTriangle t = new AreaOfTheTriangle();

        t.b = 10;
        t.h = 5;

        float result = t.calculate();
        System.out.println("Area of the triangle is: " + result);
    }
}