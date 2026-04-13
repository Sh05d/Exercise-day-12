package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        // Shape class objects
        System.out.println("Object s1:");
        Shape s1 = new Shape();
        System.out.println(s1.toString());
        s1.setColor("light green");
        System.out.println("color of s1 after set color "+s1.getColor());
        s1.setFilled(false);
        System.out.println("filled of s1 after set filled "+s1.isFilled());
        System.out.println("\n-----------------------");


        System.out.println("Object s2:");
        Shape s2 = new Shape("blue", true);
        System.out.println(s2.toString());
        s2.setColor("light blue");
        System.out.println("color of s2 after set color "+s2.getColor());
        s2.setFilled(false);
        System.out.println("filled of s2 after set filled "+s2.isFilled());
        System.out.println("\n-----------------------");



        System.out.println("Object s3:");
        Shape s3 = new Shape("red", false);
        System.out.println(s3.toString());
        s3.setColor("dark red");
        System.out.println("color of s3 after set color "+s3.getColor());
        s3.setFilled(true);
        System.out.println("filled of s3 after set filled "+s3.isFilled());
        System.out.println("\n-----------------------");



        // Circle class objects
        System.out.println("Object c1:");
        Circle c1 = new Circle();
        System.out.println(c1.toString());
        c1.setColor("purple");
        System.out.println("color of c1 after set color "+c1.getColor());
        c1.setFilled(false);
        System.out.println("filled of c1 after set filled "+c1.isFilled());
        c1.setRadius(1.3);
        System.out.println("radius of c3 after set radius "+c1.getRadius());
        System.out.println("Object c1: "+c1.toString());
        System.out.println("Area of c1 is "+c1.getArea());
        System.out.println("Perimeter of c1 is "+c1.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object c2:");
        Circle c2 = new Circle(2.5);
        System.out.println(c2.toString());
        c2.setColor("white");
        System.out.println("color of c2 after set color "+c2.getColor());
        c2.setFilled(false);
        System.out.println("filled of c2 after set filled "+c2.isFilled());
        System.out.println("Object c2: "+c2.toString());
        System.out.println("Area of c2 is "+c2.getArea());
        System.out.println("Perimeter of c2 is "+c2.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object c3:");
        Circle c3 = new Circle("black", false,2.5);
        System.out.println(c3.toString());
        c3.setRadius(1.9);
        System.out.println("radius of c3 after set radius "+c3.getRadius());
        System.out.println("Area of c3 is "+c3.getArea());
        System.out.println("Perimeter of c3 is "+c3.getPerimeter());
        System.out.println("\n-----------------------");



        // Rectangle class objects
        System.out.println("Object r1:");
        Rectangle r1 = new Rectangle();
        System.out.println(r1.toString());
        r1.setColor("yellow");
        System.out.println("color of r1 after set color "+r1.getColor());
        r1.setFilled(false);
        System.out.println("filled of r1 after set filled "+r1.isFilled());
        System.out.println("Object r1: "+r1.toString());
        System.out.println("Area of r1 is "+r1.getArea());
        System.out.println("Perimeter of r1 is "+r1.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object r2:");
        Rectangle r2 = new Rectangle(6,5);
        System.out.println(r2.toString());
        r2.setLength(8);
        System.out.println("length of r2 after set length "+r2.getLength());
        System.out.println("Area of r2 is "+r2.getArea());
        System.out.println("Perimeter of r2 is "+r2.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object r3:");
        Rectangle r3 = new Rectangle("gray", true,4,7);
        System.out.println(r3.toString());
        r2.setWidth(5);
        System.out.println("width of r3 after set width "+r3.getLength());
        System.out.println("Area of r3 is "+r3.getArea());
        System.out.println("Perimeter of r3 is "+r3.getPerimeter());
        System.out.println("\n-----------------------");




        // Square class objects
        System.out.println("Object sq1:");
        Square sq1 = new Square();
        System.out.println(sq1.toString());
        sq1.setColor("dark green");
        System.out.println("color of sq1 after set color "+sq1.getColor());
        System.out.println("Object sq1: "+sq1.toString());
        System.out.println("Area of sq1 is "+sq1.getArea());
        System.out.println("Perimeter of sq1 is "+sq1.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object sq2:");
        Square sq2 = new Square(4);
        System.out.println(sq2.toString());
        sq2.setFilled(false);
        System.out.println("filled of sq2 after set filled "+sq2.isFilled());
        sq2.setSide(4.5);
        System.out.println("side of sq2 after set side "+sq2.getSide());
        System.out.println("Object sq2: "+sq2.toString());
        System.out.println("Area of sq2 is "+sq2.getArea());
        System.out.println("Perimeter of sq2 is "+sq2.getPerimeter());
        System.out.println("\n-----------------------");



        System.out.println("Object sq3:");
        Square sq3 = new Square("orange",false,9);
        System.out.println(sq3.toString());
        sq3.setSide(6);
        System.out.println("side of sq3 after set side "+sq3.getSide());
        System.out.println("Area of sq3 is "+sq3.getArea());
        System.out.println("Perimeter of sq3 is "+sq3.getPerimeter());
        System.out.println("\n-----------------------");


    }
}
