//Create an abstract class Compartment to represent a rail coach. 
// Provide an abstract function notice in this class. 
// Derive FirstClass, Ladies, General, Luggage classes from the compartment class. 
// Override the notice function in each of them to print notice suitable to the type of the compartment. 
// Create a class TestCompartment. 
// Write main function to do the following: Declare an array of Compartment of size 10. 
// Create a compartment of a type as decided by a randomly generated integer in the range 1 to 4. 
// Check the polymorphic behavior of the notice method. 

import java.util.Random;

abstract class Compartment{
    abstract void notice();
}
class FirstClass extends Compartment{
    @Override
    public void notice(){
        System.out.println("This is First Class Compartement. ");
    }
}
class Ladies extends Compartment{
    @Override
    public void notice(){
        System.out.println("This is Ladies Compartement. ");
    }
}
class General extends Compartment{
    @Override
    public void notice(){
        System.out.println("This is General Compartement. ");
    }
}
class Luggage extends Compartment{
    @Override
    public void notice(){
        System.out.println("This Compartement is for Luggages. ");
    }
}

//class TestCompartment{} // main() inside this ...
public class Q41{
    public static void main(String[] args){
        Compartment[] compartment = new Compartment[10];
        Random rand = new Random();

        for (int i=0; i<compartment.length; i++){
            int type = rand.nextInt(4)+1;
            switch(type){
                case 1:
                    compartment[i] = new FirstClass();
                    break;
                case 2:
                    compartment[i] = new Ladies();
                    break;
                case 3:
                    compartment[i] = new General();
                    break;
                case 4:
                    compartment[i] = new Luggage();
                    break;
            }
        }
        for (int i = 0; i < compartment.length; i++) {
            compartment[i].notice();
        }
    }
}