//Create a base class Fruit which has name, taste and size as its attributes. 
// A method called eat () is created which describes the name of the fruit and its taste. 
// Inherit the same in 2 other class Apple and Orange and override the eat () method to represent each fruit taste. 
// Experiment with declaring the attributes as private, protected and default.

class Fruit{
    private String name;
    protected String taste;
    int size;

    Fruit(String name, String taste, int size){
        this.name = name;
        this.taste = taste;
        this.size = size;
    }
    public  String getName(){
        return name;
    }
    public void eat(){
        System.out.println("This is "+ getName() +", it's taste like fruit");
    }
}
class Apple extends Fruit{
    Apple(String name, String taste, int size){
        super(name,taste,size);
    }
    @Override
    public void eat(){
        System.out.println("This is "+ getName() +", it tastes " + taste);
    }
}
class Orange extends Fruit{
    Orange(String name, String taste, int size){
        super(name,taste,size);
    }
    @Override
    public void eat(){
        System.out.println("This is "+getName()+", it tastes " + taste);
    }
}
public class Q40{
    public static void main(String[] args){
        Fruit obj = new Fruit("fruit","normal",4);
        Apple obj1 = new Apple("apple","Sweet",5);
        Orange obj2 = new Orange("orange","Sour",3);
        obj.eat();
        obj1.eat();
        obj2.eat();
    }
}
