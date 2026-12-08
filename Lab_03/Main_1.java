/* Java program that showcases object-oriented principles */
abstract class Animal { 
    private String name; // Encapsulation: private field hidden from direct external access
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) { // Encapsulation: controlled setter with validation
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative for " + name); 
        }
    }

        public abstract void makeSound(); // Abstraction: declares behavior without implementation

    public void Details(){
        System.out.println("Name :" + this.name);
        System.out.println("Age:" + this.age);

    }
}

class Dog extends Animal{ // Inheritance: Dog inherits from Animal
    public Dog(String name, int age) {
        super(name, age);
    }

    public void makeSound(){ // Polymorphism (runtime overriding) & Abstraction implementation
        System.out.println(getName() + " BARK!");
    }

}

class Cat extends Animal { // Inheritance: Cat inherits from Animal
    public Cat(String name, int age) {
        super(name, age);
    }

    public void makeSound() { // Polymorphism (runtime overriding) & Abstraction implementation
        System.out.println(getName() + " Meow!");
    }
}

public class Main_1 {
    public static void main(String[] args){
        Animal rex = new Dog("Rex", 3); 
        Animal whiskers = new Cat("Whiskers", 2); 

        Animal[] animals = { rex, whiskers }; 
        for (Animal animal : animals) {
            animal.Details(); // Inheritance: inherited concrete method called on Animal reference
            animal.makeSound(); // Polymorphism: dynamic dispatch calls Dog or Cat version at runtime
        }


    }
}