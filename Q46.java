//A class named Rectangle has two data members length and width. 
// Two constructors have been created for the class; one is non-parameterized, and another is parameterized. 
// The non parameterized constructor initializes both the data member by 1 and the parameterized argument initialize both data member by the argument of the constructor. 
// One class named Cuboid is created that extends class Rectangle that has one data member named height. 
// This class has two constructor and one method. 
// The constructor are; one is non-parameterized and another is parameterized. 
// The non parameterized constructor initializes the data member height by 1 and the parameterized argument initialize the data member by the argument of the constructor. 
// The method of the class is volume() that return the volume computed by the formula length*breadth*height. 
// Create another class for main() method and an object of class Cuboid that takes no argument. 
// Call the method volume() using the object and print the returned result. 
// Create another object of class Cuboid that takes one argument and print the volume of the cuboid.

class Rectangle{
private int length;
private int width;
Rectangle(){
    this.length=1;
    this.width=1;
}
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
}
class Cuboid extends Rectangle{
private int height;
Cuboid(){
    super();
    this.height=1;
}
Cuboid(int height){
    super();
    this.height=height;
}
Cuboid(int length, int width, int height) {
    super(length, width);
    this.height = height;    
}
public int getHeight(){
    return (height);
}
int volume(){
        System.out.println("This is the volume of the Cuboid.");
        return (getHeight()*getLength()*getWidth());
    }
}
public class Q46{
    public static void main(String[] args){
        Cuboid obj1 = new Cuboid();
        Cuboid obj2 = new Cuboid(2);

        System.out.println(obj1.volume());
        System.out.println(obj2.volume());

    }
}

