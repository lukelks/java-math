/*
*Topic 6
* Class and Objects
* -> A class is a blueprint or template for creating objects
* ->A class defines the properties(fields) and behaviours (methods) that objects of thst
* class will have
* Objects are instances of a class
* ->each object has its own unique set of values for the defined field
*
* Syntax for creating a class
* modifier class ClassName{
*      modifier field 1;
*      modifier field 2;
* modifier constructorName(parameter){
* //constructor body
* }
* modifier returnType methodName(parameter){
* //method body
* }
* modifier-> This is the access modifier that can be public,private or protected
* ClassName-> A valid name for the class.it must begin with capital letter
* fields->Attributes
* Constructor-> A special method that is used to initialize an object
* Paremeters-> These are variables of the class
* Method->Function that defines  the behaviour of the class
*
* Write a java program with class name Rectangle(). The class  should have length and width
* Its field and use getArea() and getFieldPerimeter() method to return area of perimeter of
* the rectangle using rect as an object
 */

public class Rectangle {
    //define the field
    private double length;
    private double width;

    //constructor
    public Rectangle(double length, double width){
        this.length = length;
        this.width= width;
    }

        //method
        public double getArea(){
            return length * width;

        }
        public double getPerimeter(){
            return 2 * (length * width);

        }
        public static void main(String[] args ) {
            //create the object of the class with arguement
            Rectangle rect = new Rectangle(12.0,  7.84);
            double area = rect.getArea();
            double perimeter= rect.getPerimeter();
            //print area and perimeter
            System.out.println("Area of the rectangle is:" +area);
            System.out.println("Perimeter of a rectangle is:"+perimeter);

        }

    }


/*Write a java program  with a class called student, with name, admN and age as attributes .
*Create an objet student that accepts the values for name, admNo and age from  the user
* the print the output provided by the user
 */
