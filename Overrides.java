// Solid principles And Do not repeat yourself
// Builder Design Patterns
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound(){
        System.out.println("Meow......");
    }
}
public class Overrides {
    public static void main(String[] args) {
        Animal myDog = new Dog(); 
        myDog.sound(); 
        Animal yourDog = new Animal();
        yourDog.sound();
        Animal myCat = new Cat();
        myCat.sound();
    }
}
