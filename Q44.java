//Create a class “Shape” with a method “getArea()” that returns the area of the shape. 
// Create a subclass “Rectangle” that extends “Shape” and adds fields “length” and “width” and overrides the “getArea()” method to return the area of the rectangle. 
// Create a subclass “Box” that extends “Rectangle” and adds a field “height” and overrides the “getArea()” method to return the surface area of the box.

// Create an object of the “Shape” class and call the “getArea()” method.
// Create an object of the “Rectangle” class and call the “getArea()” method.
// Create an object of the “Box” class and call the “getArea()” method.

class Shape{
    int getArea(){
        System.out.println("This is the area for shape.");
        return 0;
    }
}
class Rectangle extends Shape{
private int length;
private int width;
Rectangle(int length, int width){
    this.length=length;
    this.width=width;
}
public int getLength(){
    return (length);
}
public int getWidth(){
    return (width);
}
@Override
int getArea(){
        System.out.println("This is the area for Rectangle.");
        return (getLength()*getWidth());
    }
}
class Box extends Rectangle{
private int height;
Box(int length, int width, int height){
    super(length, width);
    this.height=height;
}
public int getHeight(){
    return (height);
}
@Override
int getArea(){
        System.out.println("This is the Surface area of the Box.");
        return (2*(getHeight()*getLength() + getHeight()*getWidth() + getLength()*getWidth()));
    }
}
public class Q44{
    public static void main(String[] args){
        Shape obj1 = new Shape();
        Rectangle obj2 = new Rectangle(2,2);
        Box obj3 = new Box(2,2,2);
        System.out.println(obj1.getArea());
        System.out.println(obj2.getArea());
        System.out.println(obj3.getArea());

    }
}

