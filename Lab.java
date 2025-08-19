import java.util.*;
public class Lab{
   public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int l1=sc.nextInt();
        int l2=sc.nextInt();
        int l3=sc.nextInt();
        int n=sc.nextInt();
        int a[]={l1,l2,l3};
        
       if(n<=l1)
        System.out.println("L1");
    if(n>l1&&n<=l2)
     System.out.println("L2");
    if(n>l2 &&n<=l3)
    System.out.println("L3");



    //     if(n<=l1){
    //         count+=1;
    //     }
    //    if(n<=l2){
    //        count+=1;
    //    }
    //    if(n<=l3){
    //      count+=1;
    //    }

    // int [] a={l1,l2,l3};
    // for(int i=0;i<3;i++){
    //     if(n<=a[i]){
    //         count++;
    //     }
    // }
    //    System.out.println(count);
   }
}