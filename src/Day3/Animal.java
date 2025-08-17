package Day3;

public class Animal {
    public void sound() {
        System.out.println("Animal sounds like Roar........");
    }

    public static void main(String[] args) {
        
        Animal a = new Animal();
        a.sound(); 

        Animal c = new Cat();
        c.sound(); 

        Animal b = new Bird();
        b.sound(); 
    }
}


class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat sounds like mewo.....");
    }
}


class Bird extends Animal {
    @Override
    public void sound() {
        System.out.println("Bird's sounds like chwiiii....");
    }
}
