import java.util.Scanner;
import java.util.Vector;
public class Vectorpro{
     public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    Vector <Integer> numbers=new Vector<>();
    int n=sc.nextInt();
    for(int i=0;i<n;i++){
        numbers.add(sc.nextInt());
    }
    System.out.println(numbers);

}
}