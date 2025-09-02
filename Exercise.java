/*
*write a java program that calculates the sum of all even numembres between 1 and 100
* using a for loop
 */

public class Exercise {
    public static void main(String[] args){
        int sum=0;

        for(int k=1; k<=100; k++){
            if(k % 2 ==0){
                sum +=k;

            }

        }
        System.out.println("The sum of all even numbers between 1 and 100 is:"+sum);
    }
}
