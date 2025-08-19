import java.util.Scanner;
import java.util.Vector;
public class Flower{
     public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    Vector <String> flower=new Vector<>();
    int n=sc.nextInt();
    sc.nextLine();
    for(int i=0;i<n;i++){
        flower.add(sc.nextLine());
    }
    System.out.println(flower);
    int q=sc.nextInt();
    for(int i=0;i<q;i++){
        String p=sc.next().toUpperCase();
        switch(p){
            case "ADD":
                
                flower.add(sc.next());
                break;
            case "INSERT":
               
                flower.insertElementAt(sc.next(),sc.nextInt());
                break;
            case "UPDATE":
               
                flower.set(sc.nextInt(),sc.next());
                break;
            case "REMOVE":
                
                flower.remove(sc.nextInt());
                break;
            case "SEARCH":
                
                if(flower.contains(sc.next())){
                    System.out.println("Element Found");
                    
                }
                else{
                    System.out.println("Element Not Found ");
                    
                }
                break;
            case "DISPLAY":
                 System.out.println(flower);
                 break;
            case "COUNT":
                  flower.size();
                  break;
            case "RETRIVE":
                
                 flower.get(sc.nextInt());
                 break;
            default:
                System.out.println("Enter valid input");


                
        }
    }




}
}