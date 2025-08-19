import java.util.*;
class parent{
    void parentprop(){
        System.out.println("Parent properties");
    }
}
class child1 extends parent{
    void child1prop(){
        System.out.println("Child properties");
    }
}
class child2 extends parent{
    void child2prop(){
        System.out.println("Grandchid properties");
    }
}


public class Hierarichal{
    public static void main(String[] args){
        child1 c1=new child1();
        System.out.println("Child-1 Accessing properties");
        c1.parentprop();
        c1.child1prop();
        System.out.println("Child-2 Accessing properties");
        child2 c2=new child2();
        c2.parentprop();
        c2.child2prop();
    }
}