/*
*methods and constructors
* method->fuction defined with a class that def
* the behaviour of class
*
* Construtor->Aspecial method used to initialize object
* of a class
*
* They have the same name as class
* It is called when object of a class is created
* using NEW keyword/oparator
*
* Constructor overloading-> This is where the same
* Constructor is defined with different parameters.
*
* Method overloading -> is when we define a method with
* the same name multiple times with the different types
* or number of parameters
*
* Access modifier/specifier
* Public->members of the class are accessible
* from anywhere in the program
* Private->Here, members are only accessible
* within the class they are defined.
* protected-> members are accessible within the
* same and within subclasses of that class.
*
* Default-> No modifier defined
* members are accessible within the same packages
* but not outside the package.
*
* Types of methods
* Accessors method->They are used to get values of data
* members.They are also called getters
* They use the keyword GET
* Mutator method->Used to set values of data
* members.they are reffered to as setters.
* They use keyword SET
* Manager method-> Manage the class
* e.g.Constructors
*     destructors
* auxiliary Method-> they assist other member function.
*
* Parameters->These are variables defined in  function
* Arguement->are value of the values of the parameter that are
* initialized at the method calling
* Example
* Create a circle with a constructor that takes the radius parameter and
* method to calculate the area and circumferance of the circle
*
 */

public class Circle {
    //define
    private double radius;
    //define the constructor
    public Circle(double radius){
        this.radius=radius;
    }
    //define the method
    public double GetArea(){
        return Math.PI*radius*radius;
    }
    public double GetCircumference(){
        return 2 * Math.PI * radius;
    }
    public static void main(String[] args) {
        Circle circle1 = new Circle(14.5);
        double area =circle1.GetArea();
        double circumference = circle1.GetCircumference();

        System.out.println("Area of the circle is"+area);
        System.out.println("Circumference of the circle is"+circumference);
    }
}

