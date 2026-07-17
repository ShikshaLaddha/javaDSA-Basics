class Area{
    void area(){
        System.out.println("display area");
    }
}
class Circle extends Area{//single inheritance
    void area(int r){
        System.out.println(3.14*r*r);
    }
}
class triangle extends Area{//hierarchical inheritance
    void area(int b, int h){
        System.out.println(0.5*b*h);
    }
}
class equilateral extends triangle{//multilevel inheritance
    void area(int a){
        System.out.println(1.73*a*a/4);
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        c1.area(5);
        triangle t1 = new triangle();
        t1.area(10, 20);
        equilateral e1 = new equilateral();
        e1.area(10);
    }
}
