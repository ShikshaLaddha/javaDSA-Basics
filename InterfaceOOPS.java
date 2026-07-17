interface Animal {
    int eyes=2;
    void eat();//by default public and abstract
    void sleep();
}
interface herbivore{
    void eatGrass();
}
class horse implements Animal,herbivore {
    public void eat() {
        System.out.println("Horse eats grass");
    }
    public void sleep() {
        System.out.println("Horse sleeps in stable");
    }
    public void eatGrass() {
        System.out.println("Horse eats grass");
    }
}
public class InterfaceOOPS {
    public static void main(String[] args) {
        horse h = new horse();
        h.eat();
        h.sleep();
        h.eatGrass();
        System.out.println(h.eyes); //accessing interface variable
    }
}
