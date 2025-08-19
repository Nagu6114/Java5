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
        // display();
        System.out.println("Car Capacity:"+batterycapacity+"kwh");
    }

}
class child extends electriccar{
    int autopilotversion;
    void alldisplay(){
        display();
        electricdisplay();
        System.out.println("Autopilotversion" +autopilotversion);
    }
}
public class Multilevelinheritance{
       public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // car c1=new car();
        // electriccar e1=new electriccar(); 
        child ch1=new child();
        System.out.println("Enter Car Brand");
        ch1.brand=sc.nextLine();
         System.out.println("Enter Car Year");
         ch1.year=sc.nextInt();
         System.out.println("Enter Car Capacity");
         ch1.batterycapacity=sc.nextInt();
         System.out.println("Enter Autopilot Version");
         ch1.autopilotversion=sc.nextInt();

         //car details
         
         ch1.alldisplay();

       } 
}