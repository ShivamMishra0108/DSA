package OOP;

public class Polymorphism {

    public static class Dog{
        void speak(){
            System.out.println("Bhau Bhau");
        }
    }

    public static class Cat{
        void speak(){
            System.out.println("Meow Meow");
        }
    }

    public static class Lion{
        void speak(){
            System.out.println("ghrraaaaaaa");
        }
    }

    public static class Human{
        void speak(){
            System.out.println("Hello");
        }
    }

    static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        Human you = new Human();
        Lion sher = new Lion();

        d.speak();
        c.speak();
        you.speak();
        sher.speak();
    }
}
