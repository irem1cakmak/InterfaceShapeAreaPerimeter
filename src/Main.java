//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Square square = new Square();
        square.squareSideLength(7.5);
        System.out.println("Square's Area: " + square.calculateArea());
        System.out.println("Square's Perimeter: " + square.calculatePerimeter());
        Ractangle ractangle=new Ractangle();
        ractangle.rectangleSideLength(15,5.5);
        System.out.println("Rectangle's Area: " + ractangle.calculateArea());
        System.out.println("Rectangle's Perimeter: " + ractangle.calculatePerimeter());
        Circle circle=new Circle();
        circle.circleRadius(4);
        System.out.println("Circle's Area: " + circle.calculateArea());
        System.out.println("Circle's Perimeter: " + circle.calculatePerimeter());
        Triangle triangle=new Triangle(1.5,3,4);
        System.out.println("Triangle's Area: " + triangle.calculateArea());
        System.out.println("Triangle's Perimeter: " + triangle.calculatePerimeter());

    }
}