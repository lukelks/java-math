/*
*Write a program in java in illustrate the method overloading concept by the defining a method called
* The method should be used to calculate area of triangle,trapezium,cylinder e.t.c
 */

public class AreaMethodOverloading {
    public int area(int base, int height){
        return(base*height) / 2;

    }
    public int area(int a, int b,int h){
        return(a + b) / 2 * h;
    }
    public double area(double radius, double height){
        return(2 * Math.PI * radius * radius) + (Math.PI*radius * radius);
    }
    public int area(int length){
        return length * length;
    }
    public static void main(String[] args){
        AreaMethodOverloading obj1 = new AreaMethodOverloading();

        System.out.println("Area of a triangle is: " + obj1.area(8,6));
        System.out.println("Area of a trapezium is: " + obj1.area(4,5,9));
        System.out.println("Area of a cylinder is: " + obj1.area(7.4,21.5));
        System.out.println("Area of a square is: " + obj1.area(26));

        /*
        *write a java program that illustrate method overloading concept by creating a method Add() The
        * concept different number of parameter and type the add the values provided as arguement in each
        * invoke the method and display the results using object add1
         */
    }
}
