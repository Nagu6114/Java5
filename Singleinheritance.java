import java.util.*;
class car{
    String brand;
    int year;
    void display(){
         System.out.println("Car Brand:"+brand);
          System.out.println("Car Year:"+year);
    }
}
class electriccar extends car{
    int batterycapacity;
    
    void electricdisplay(){
        display();
        System.out.println("Car Capacity:"+batterycapacity+"kwh");
    }

}


public class Singleinheritance{
       public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        car c1=new car();
        electriccar e1=new electriccar(); 
        System.out.println("Enter Car Brand");
        e1.brand=sc.nextLine();
         System.out.println("Enter Car Year");
         e1.year=sc.nextInt();
         System.out.println("Enter Car Capacity");
         e1.batterycapacity=sc.nextInt();
         //car details
         
         e1.electricdisplay();

       } 
}