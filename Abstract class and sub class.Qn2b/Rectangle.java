public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height,
                     String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        width = width * factor;
        height = height * factor;
    }

    @Override
    public String toString() {
        return "Rectangle [width=" + width +
                ", height=" + height + "]";
    }
}
