
abstract class Shape {

   
    abstract void calculateArea();

    
    void displayShape() {
        System.out.println("This is a shape");
    }
}


class Circle extends Shape {

    double radius = 5;

  
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}


class Rectangle extends Shape {

    double length = 4;
    double breadth = 6;

   
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

public class ShapeMain {
    public static void main(String[] args) {

      

        Shape s1 = new Circle();
        s1.displayShape();
        s1.calculateArea();

        Shape s2 = new Rectangle();
        s2.displayShape();
        s2.calculateArea();
    }
}
