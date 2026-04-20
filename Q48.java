//Create an interface named Person that has methods which is extended by class named Employee. 
// The methods in the class person have common features that are abstract and needs to be overridden by the Employee class. 
// Declare few static variables and methods in Person interface and access them from main. 
// Create instance of Employee class and access the abstract methods of Person class.

//last 6 questions : https://chatgpt.com/share/69e528c5-fbcc-83e8-b2e3-728f7f47062f

interface Person {

    // public static final by default
    String Organisation = "ABC Company";
    int MinAge = 18;

    void getDetails();
    void showRole();

    static void showPolicy() {
        System.out.println("The company policy is to follow company rules...");
    }
}

class Employee implements Person {

    private String name;
    private int age;

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void getDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Age: " + age);

        if (age < MinAge) {
            System.out.println("Child Labour!");
        }
    }

    @Override
    public void showRole() {
        System.out.println("Role: Employee");
    }
}

public class Q48 {
    public static void main(String[] args) {

        // Access static variables
        System.out.println("Organization: " + Person.Organisation);
        System.out.println("Minimum Age: " + Person.MinAge);

        // Access static method
        Person.showPolicy();

        System.out.println();

        // Object creation
        Employee emp = new Employee("John", 25);

        emp.getDetails();
        emp.showRole();
    }
}