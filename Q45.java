//Write a program in Java with class Circle with the data fields radius of type double. 
// The methods are area(), set_width() , perimeter(), and circumference(). 
// Create another class named Cylinder that inherit the class Circle. 
// The class Cylinder has data filed named height and method named volume(). 
// The method volume will call area() and store its result to compute the volume of the cylinder. 
// Create another class that has main() method and create an object of Cylinder class. 
// Initialize the property of cylinder class and compute the volume of the cylinder in main() method. 
// Display the result of the area and volume of the class.

class Circle{
    private double radius;
    Circle(double radius){
        this.radius=radius;
    }
    public double getRadius(){
        return radius;
    }
    double area(){
        System.out.println("This is the area for Circle.");
        return 3.14*getRadius()*getRadius();
    }
    void set_width(double diameter){
        this.radius=diameter/2;
        System.out.println("New width set.\nDiameter = "+diameter);
    }
    double perimeter(){
        System.out.println("This is the perimeter for Circle.");
        return 2*3.14*getRadius();
    }
    double circumference(){
        return(this.perimeter());
    }
}
class Cylinder extends Circle{
private double height;
Cylinder(double radius, double height){
    super(radius);
    this.height=height;
}
public double getHeight(){
    return (height);
}

double volume(){
        double are = area();
        System.out.println(are);
        System.out.println("This is the volume of Cylinder.");
        return (are*getHeight());
    }
}
public class Q45{
    public static void main(String[] args){
        Cylinder obj1 = new Cylinder(2,10);
        System.out.println(obj1.area());
        System.out.println(obj1.volume());

    }
}
