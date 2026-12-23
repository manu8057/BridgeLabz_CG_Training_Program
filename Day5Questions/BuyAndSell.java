package Day5Questions;
import java.util.*;
public class BuyAndSell {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int max=0;
    int minprice=Integer.MAX_VALUE;
    int buy=0;
    int sell=0;
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
      int profit=arr[i]-minprice;
      if(profit>max){
        max=profit;
        buy=minprice;
        sell=arr[i];
      }
      if(arr[i]<minprice){
        minprice=arr[i];
      }
    }
    System.out.println("Maximum profit  "+max+" buy -->"+buy + "Sell "+sell);
  }
}
