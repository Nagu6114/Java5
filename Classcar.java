import java.util.*;
class car{
    String brand;
    int year;
    void display(){
         System.out.println("Car Brand:"+brand);
          System.out.println("Car Year:"+year);
    }
}


public class Classcar{
       public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        car c1=new car();
        System.out.println("Enter Car Brand");
        c1.brand=sc.nextLine();
         System.out.println("Enter Car Year");
         c1.year=sc.nextInt();
         //car details
         c1.display();

       } 
}