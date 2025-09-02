    class Animal{
        String name;
        int age;

        public Animal(String name, int age){
            this. name = name;
            this.age = age;
        }
        public void makeSound(){
            System.out.println("All animals make sound");
        }
    }

    class Dog extends Animal{
        String breed;
        public Dog(String name, int age) {
            super(name, age);
            this.breed = breed;
        }

        @Override
        public void makeSound(){
            System.out.println("A dog barks");
        }
    }
    public class InheritanceDemo {
        public void main(String[] args) {
            Animal myAnimal = new Animal("Domesticated animal", 4);
            myAnimal.makeSound();

            Dog myDog = new Dog("Ramos", 2);
            myDog.makeSound();

            System.out.println("My dog is called " + myDog.name + " and he is " + myDog.age + ".");
        }
    }
