package com.example.algorithms.learn;

public class LateBinding {
    class Shape {
        void draw() {
            System.out.println("Drawing a generic shape");
        }
    }

    class Circle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a circle");
        }
    }

    class Square extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing a square");
        }
    }

    public static void main(String[] args) {

        LateBinding lb = new LateBinding();
        Shape s1 = lb.new Circle(); // object thật là Circle
        Shape s2 = lb.new Square(); // object thật là Square

        s1.draw(); // JVM gọi Circle.draw()
        s2.draw(); // JVM gọi Square.draw()

    }
}
