import java.util.*;
public class Profit{
   public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        float x=sc.nextInt();
        float y=sc.nextInt();
        float sp=y*12;
        
        if(sp>=x){
            System.out.println("profit:RS."+(sp-x));
        }
        else {
            System.out.println("Loss:Rs."+(x-sp));
        }
       

   }
}