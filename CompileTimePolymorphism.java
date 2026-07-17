class Student{
    String name;
    int age;
    int rollno;

    public void printinfo(String name) {
        System.out.println(name);
    }
    public void printinfo(int age) {
        System.out.println(age);
    }
    public void printinfo(int age, int rollno) {
        System.out.println(age);
        System.out.println(rollno);
    }
}
public class CompileTimePolymorphism {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "shiksha";
        s1.age = 19;
        s1.rollno = 98;
        s1.printinfo(s1.name);
        s1.printinfo(s1.age);
        s1.printinfo(s1.age, s1.rollno);
    }
}
//In java,compile time polymorphism is achieved by method overloading,which means that we can have multiple methods with the same name but different parameters in the same class,so that the compiler can determine which method to call at compile time based on the number and type of arguments passed to the method.
//use compile time polymorphism mostly than runtime polymorphism because it is faster than runtime polymorphism because the compiler can determine which method to call at compile time,whereas in runtime polymorphism the method to be called is determined at runtime which takes more time than compile time polymorphism.
//in compile time error is given at compile time so it is better than runtime error because it is easier to debug and fix the error at compile time than at runtime.
