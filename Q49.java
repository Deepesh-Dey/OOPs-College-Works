// Create an abstract class named Phone that has two method call() and sms(). 
// Two interface is created named Camera and MusicPlayer. 
// The interface Camera has two methods named click(), and record(). 
// The interface named MusicPlayer has three methods named play(), pause() and stop(). 
// One class named SmartPhone inherit the class Camera and implements the two interface. 
// The class override all the methods of abstract class and interfaces. 
// Create an object of class SmartPhone and call the methods of abstract class and interfaces. 
// Create reference of Phone, Camera and MusicPlayer and call the corresponding methods of abstract class and interfaces using the object of class SmartPhone.

abstract class Phone {
    abstract void call();
    abstract void sms();
}

interface Camera{
    void click();
    void record();
}

interface MusicPlayer{
    void play();
    void pause();
    void stop();
}

class SmartPhone extends Phone implements Camera, MusicPlayer{

    @Override
    void call(){
        System.out.println("Calling ...");
    }

    @Override
    void sms(){
        System.out.println("Message sent ...");
    }

    @Override
    public void click(){
        System.out.println("Say Cheese ...");
    }

    @Override
    public void record(){
        System.out.println("Lights, Camera, Action ...");
    }

    @Override
    public void play(){
        System.out.println("Nacho sab ...");
    }

    @Override
    public void pause(){
        System.out.println("Thahero sab ...");
    }

    @Override
    public void stop(){
        System.out.println("Ruko sab ...");
    }
}

public class Q49{
    public static void main (String[] args){
        SmartPhone obj = new SmartPhone();
        obj.call();
        obj.sms();
        obj.click();
        obj.record();
        obj.play();
        obj.pause();
        obj.stop();

        System.out.println();

        Phone obj1 = new SmartPhone();
        obj1.call();
        obj1.sms();

        System.out.println();

        Camera obj2 = new SmartPhone();
        obj2.click();
        obj2.record();

        System.out.println();

        MusicPlayer obj3 = new SmartPhone();
        obj3.play();
        obj3.pause();
        obj3.stop();
    }
}