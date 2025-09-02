/*
*countinue statement is used to skip the current iteration off the  the loop and move to the next
* iteration
* when the condition specified  is met, countinue only skip the iteration  specified but contain
* print the rest of iteration
 */

public class ContinueStatement {
    public static void main(String[] args){

        for(int i=20; i<=50;i++){
            if(i==35){
                continue;
            }
            System.out.println(i);
        }
    }
}
/*
in the program above  only 35 will be skipped in the iteration  while the rest
will be printed
 */
