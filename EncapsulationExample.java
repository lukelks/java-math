/*
*Encapsulation is the process of hiding the internal details of a class and only exposing
* neccessary fuctionalities through methods
* it ensures security and control over data class
*
* it uses the following features
* Private  variables to restrict direct access
* provides getter and setter method to a ccess and update private data
* Example:
* Create a class bank account with getbalance() , withdraw() and deposit() methods
* use these concepts and features of encapsulation to create a program that clearly
* shows how encapsulation can be archieved in java
 */
class BankBalance{
    private double balance; //private variable

    //create a constructor method
    public BankBalance(double initialBalance){
        this.balance=initialBalance;
    }
    //agetter method to access balance
    public double getBalance(){
        return balance;
    }
    //setter  method to update balance
    public void deposit(double amount){
        if(amount >0){
            balance +=amount;
            System.out.println("Amount withdraw is ="+amount);
        }
    }
}


public class EncapsulationExample {
    public void main(String[] args){
        BankBalance account = new BankBalance(15000);



    }
}
