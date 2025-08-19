import java.util.*;
class grandfather{
    String grandfatherproperty;
   
    void display(){
         System.out.println("Car Brand:"+grandfatherproperty);
         
    }
}
class raman extends grandfather{
    int batterycapacity;
    
    void electricdisplay(){
        // display();
        System.out.println("Car Capacity:"+batterycapacity+"kwh");
    }

}
class  suresh extends raman{
    int autopilotversion;
    void alldisplay(){
        display();
        electricdisplay();
        System.out.println("Autopilotversion" +autopilotversion);
    }
}
class arjun extends suresh{

}
public class Casestudy{
       public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // car c1=new car();
        // electriccar e1=new electriccar(); 
        arjun gen=new arjun();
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