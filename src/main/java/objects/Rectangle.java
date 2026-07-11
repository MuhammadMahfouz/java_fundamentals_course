package objects;

public class Rectangle {
    private double length;
    private double width;
    private double side;

    // Default Constructor
    // Its purpose to set up the initial state of the object
    public Rectangle(){
        setLength(0);
        setWidth(0);
    }

    // All args constructor
    public Rectangle(double length, double width){
        setLength(length);
        setWidth(width);
    }

    double calculatePerimeter() {
        return (2 * length) + (2 * width);
    }
    double calculateArea() {
        return (length * width);
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }
}
