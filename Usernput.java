/* write java class "userinput" that accepts different data types
 *using the scanner class the prints them on screen
 */
import java.util.*;
    public class Usernput{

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

            double  BMI=weight/(height * height);

            //print the output
            System.out.println(" Hi, I am"+ name+ "and I am"+age+"Years old");
            System.out.println("Hello"+name+","+"Your BMI Index is"+BMI);
            System.out.println("");


        }
    }

