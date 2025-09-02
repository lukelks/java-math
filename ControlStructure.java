/*
*They are used to control the flow off execution of a program
* In java there are two types of control structure
* selection structure
* Repetition structure
*
* Selection structure are used when there are conditions to be tested and based
* on  the condition some statements are executed in sequence
* example of selection structure
*
* if
* switch case
*
* if statement are divided in three
* if
* if/else
* nested if/else
*
* if
* used to execute  block of codes only if the specified condition is true
* syntax
* if(condition)
* {
* //block of code to execute if the condition is true
* }
* Write a java program that print the number entered if the number is positive
* else{
* block of code executed if the condition is false;
* }
 */
import java.util.*;
public class ControlStructure {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of your choice:");
        int num=sc.nextInt();

        if(num>=0){
            System.out.println(num);

        }
    }
}
