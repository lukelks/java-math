/*

*create aclass vehicle with a method start() that is inherited by class class and electric
with driver and charge battery() method respectively. illustrate how mult level inheritance
can be implemented in this program
 */
class vehicle{
    void Start(){

        System.out.println("The  vehicle is starting");
    }
}
class car extends vehicle{
    void Drive(){
        System.out.println("The car is driving");
    }
}
class ElectricCar extends car{
    void chargebattery(){
        System.out.println("The car is charging");
    }
}

public class MultiLevelInheritanceSample {
    public void main(String[] args){
        ElectricCar tesla= new ElectricCar();

        //calling the method from all level of inheritance
        tesla.Start();
        tesla.Drive();
        tesla.chargebattery();
    }
}

