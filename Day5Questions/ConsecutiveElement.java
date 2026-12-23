package Day5Questions;
import java.util.*;
public class ConsecutiveElement {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the value of n");
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
      System.out.println("Enter the value of "+arr[i]);
      arr[i]=sc.nextInt();
    }
    Arrays.sort(arr);
    int max=0;
    int c=1;
    for(int i=1;i<n;i++){
      if(arr[i]==arr[i-1]) continue;
      if(arr[i]==arr[i-1]+1) c++;
      else c=1;
      max=Math.max(c,max);
    }
    System.out.println("Maximum length --" + max);
  }
}
