abstract class animal{
    abstract void walk();
    animal(){
        System.out.println("animal is created");
    }
   public void eat(){
    System.out.println("eats food");
    }
}

class horse extends animal{
    horse(){
        System.out.println("horse is created");
    }
    void walk(){
        System.out.println("walks on 4 legs");
    }
}
public class abstractOOPS {
public static void main(String[] args){
    horse h = new horse();
    h.walk();
    h.eat();
}
}