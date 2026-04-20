//Write a program to create a class named Vehicle having protected instance variables regnNumber, speed, color, ownerName and a method showData ( ) to show “This is a vehicle class”. 
// Inherit the Vehicle class into subclasses named Bus and Car having individual private instance variables routeNumber in Bus and manufacturerName in Car and both of them having showData ( ) method showing all details of Bus and Car respectively with content of the super class’s showData() method. 
class Vehicle{
    protected String regnNumber;
    protected String speed;
    protected String color;
    protected String ownerName;

    Vehicle(String regnNumber, String speed, String color, String ownerName){
        this.regnNumber = regnNumber;
        this.speed = speed;
        this.color = color;
        this.ownerName = ownerName;
    }
    public void showData(){
        System.out.println("This is a vehicle Class");
    }
}
class Bus extends Vehicle{
    private String routeNumber;

    Bus(String regnNumber, String speed, String color, String ownerName, String routeNumber){
        super(regnNumber, speed, color, ownerName);
        this.routeNumber=routeNumber;
    }
    public String getRouteNumber(){
        return (routeNumber);
    }
    @Override
    public void showData(){
        super.showData();
        System.out.println("This is a bus.\nRegistration No: "+regnNumber+"\nSpeed: "+speed+"\nColour: "+color+"\nOwner: "+ownerName+"\nRoute No: "+getRouteNumber());
    }
}
class Car extends Vehicle{
    private String manufacturerName;

    Car(String regnNumber, String speed, String color, String ownerName, String manufacturerName){
        super(regnNumber, speed, color, ownerName);
        this.manufacturerName=manufacturerName;
    }
    public String getManufacturerName(){
        return (manufacturerName);
    }
    @Override
    public void showData(){
        super.showData();
        System.out.println("This is a car.\nRegistration No: "+regnNumber+"\nSpeed: "+speed+"\nColour: "+color+"\nOwner: "+ownerName+"\nManufacturer: "+getManufacturerName());
    }
}
public class Q42{
    public static void main(String[] args){
        Vehicle obj = new Vehicle("123ABC","120km/h","default","owner_1");
        Bus obj1 = new Bus("456DEF","80km/h","white","owner_2","NH_001");
        Car obj2 = new Car("789GHI","180km/h","black","owner_3","Man_OP");
        obj.showData();
        System.out.println();
        obj1.showData();
        System.out.println();
        obj2.showData();
    }
}