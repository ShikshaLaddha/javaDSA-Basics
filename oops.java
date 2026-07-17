class Pen {   //by convention class name should start with capital letter
    String color;
    String type;

    public void write() {
        System.out.println("writing something");
    }
    public void printcolor() {
        System.out.println(this.color);
    }
    Pen(){ //non parameterized constructor
        System.out.println("constructor is called");
    }
}

class Student {
    String name;
    int age;
    int rollno;

    public void printinfo() {
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.rollno);
    }
        Student(String name, int age, int rollno){ //parameterized constructor
            this.name = name;
            this.age = age;
            this.rollno = rollno;
        }
        Student(Student s){ //copy constructor
            this.name = s.name;
            this.age = s.age;
            this.rollno = s.rollno;
        }
}
public class oops {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.color = "blue";
        p1.type = "gel";
        p1.write();
        p1.printcolor();
        Pen p2 = new Pen(); //Pen() is a constructor which is used to initialize the object,this can be used only once for each object
        p2.color = "black";
        p2.type = "ballpoint";
        p2.printcolor();
        Student s1 = new Student("shiksha", 19, 98); //new keyword is used to create an object or a space in the memory for the object
        s1.printinfo();
        Student s2 = new Student(s1); //copy constructor is used to create a new object by copying the values of an existing object
        s2.printinfo();
    }
}

//In java,we donot write distructors because java has a garbage collector which automatically destroys the objects which are not in use,so we do not need to write destructors in java.
//constructors are of three types