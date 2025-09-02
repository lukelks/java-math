public class Operators {

    public static void main(String[]args) {

        //variables
        int num1 = 8;
        int num2 = 17;
        int results;
                //arithmetic operators(for basic mathematical operation)
        results = num1 + num2;
        System.out.println("sum is:" + results);
        results=num1 * num2;
        System.out.println("product is: " + results);

        // Rational operators
        boolean isEqual = (num1 == num2);
        System.out.println(isEqual);
        boolean isNotEqual = (num1 != num2);
        System.out.println(isNotEqual);
        //logical operators
        /*
        *used to combine boolean expression
        * Logical AND (&&)
        * Logical OR(||)
        * Logical NOT(!)
         * */

        boolean x= true;
        boolean y = false;
        boolean andresults = x && y;
        System.out.println(andresults);
        boolean orResults = x || y;
        System.out.println(orResults);
        boolean notResults = !y;
        System.out.println(notResults);

        //Assignment operators
        /* used to assign value to the variables */
        int a = 2;
        a += 10;

        System.out.println(a);
          a /= 2;

          System.out.println(a);
          a *= 6;
          System.out.println(a);




    }
}


