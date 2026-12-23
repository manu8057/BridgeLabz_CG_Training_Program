package Day5Questions;
import java.util.*;
public class MaximumSum {
  public static void main(String args[]){
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the number of element");
       int n=sc.nextInt();
       int arr[]=new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }
       int max=0;
       int sum=0;
       for(int i=0;i<n;i++){
          sum=Math.max(arr[i],sum+arr[i]);
          max=Math.max(sum,max);
       }
       System.out.println("Best unbroken streak : "+max);
  }
}
