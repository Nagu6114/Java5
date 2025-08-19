import java.util.*;
interface Father{
   abstract void fatherprop();
}
interface Mother{
    abstract void motherprop();
}
class child implements Father,Mother{
   public  void fatherprop(){
        System.out.println("father properties");
    }
    public  void motherprop(){
        System.out.println("mother properties");
    }
    void childprop(){
        System.out.println("Child properties");
    }
}


public class Multiple{
    public static void main(String[] args){
        child c1=new child();
        System.out.println("Multiple Properties");
        c1.fatherprop();
        c1.motherprop();
        c1.childprop();
    }
}