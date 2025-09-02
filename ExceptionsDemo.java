/*
*Exception Handling in java
* it is a mechanism that allow a programmer to and
* recover  from  exception in  a controlled  manner
* Try-catch block
* It has two parts
* Try->block contain the code that might throw
* an exception
* Catch block->contains code that handles the
* exception throw by try block
*
* syntax:
* try{
* //code that might throw an exception
* {
* catch(exceptionType e){
* //code to handle the exception
* }
* Example
* write a java program that handles exceptions properly when:
* i) Dividing by zero
* ii) Accessing  an array element that is out of bounds
* iii)converting a non-numeric string to a number
* Your program should use try-catch block with appropriate exception types and display meaningful error messages.
*
 */

public class ExceptionsDemo {
    public void main(String[] args){
        try {
            //division by zero
            int x=10;
            int y = 0;
            int quotient = x/ y;
            System.out.println("The quotient is:");
        }
        catch( ArithmeticException e){
            System.out.println("Error:Division by is illegal!!");
        }
        try{
            //access array index out of bound
             int{18,16,21,14,23};

            System.out.println("Element index 6 is:"+age[6]);

        }
        catch(ArrayIndexOutOfBoundException e) {
            System.out.println("Error:Array index is out of bound");

        }
    try{
        //concerting non-numeric string to a number
        string city = integer.parseint
    }
}
