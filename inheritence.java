package mypack;

class Animal {
    void eat() {
        System.out.println("Animal eats food");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Puppy extends Dog {
    void play() {
        System.out.println("Puppy plays");
    }
}

public class inheritence {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.eat();
        d.bark();

        System.out.println();

        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.play();
    }
}