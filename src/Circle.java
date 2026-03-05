public class Circle implements Shape {
    private double radius;

    public void circleRadius(double radius) {
        this.radius=radius;
    }

    @Override
    public double calculateArea() {
        return radius * radius * Math.PI;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

}
