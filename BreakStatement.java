/*
*Break-> this statement is used to exit a loop immediately, skipping  the remaining
* iteration
* the condition must be specified under which the break statement will break the loop
 */

public class BreakStatement {
    public static void main(String[] args){
        for(int x=0;x<=20;x++){
            if(x==15){
                break;
            }
            System.out.println("x");
        }
    }
}
/*
In the above program the loop should print values 0-20,but when the condition specified
 in if statement is net, the  program will stop execution and exit the loop
 Therefore the output will 0-15 ignoring 16 onwards
 */