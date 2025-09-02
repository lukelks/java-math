/* write java class "userinput" that accepts different data types
*using the scanner class the prints them on screen
 */
import java.util.*;
public class UserInput{

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name");
        String name=sc.nextLine();

        System.out.println("Enter your age");
        int age = sc.nextInt();

        System.out.println("Enter your Height in Meters");
        float height= sc.nextFloat();

        System.out.println("Enter your weight in kgs");
        double weight = sc.nextDouble();


    }
}