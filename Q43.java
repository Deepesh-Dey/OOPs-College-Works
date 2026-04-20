//Create a class called Complex, which has three private instance variables –real and imaginary. 
// It contains a method called add( ) which takes one Complex object as parameter and print the added value of the calling Complex object and passes Complex object. 
// In the main method, declare two Complex objects and assign values using constructor and call the add() method. 

class Complex{
    private int real;
    private int imaginary;

    Complex(int real, int imaginary){
        this.real=real;
        this.imaginary=imaginary;
    }

    public int getReal(){
        return(real);
    }
    public int getImaginary(){
        return(imaginary);
    }

    public void add(Complex obj2){
        System.out.println("Sum = "+ (this.getReal()+obj2.getReal()) +" + "+ (this.getImaginary()+obj2.getImaginary())+ "i." );
    }
}
public class Q43{
    public static void main(String[] args){
        Complex obj1 = new Complex(1,5);
        Complex obj2 = new Complex(2,3);
        obj1.add(obj2);
    }
}