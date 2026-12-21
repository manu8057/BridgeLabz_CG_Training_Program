import java.util.*;
public class TrainArrival {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int hours=sc.nextInt();
    int minutes=sc.nextInt();
    int duration=sc.nextInt();
    int totalmin=hours*60+minutes+duration;
    int days=totalmin/1440;
    int rem=totalmin%1440;
    int arrivalhour=rem/60;
    int arrivalmin=rem%60;
    System.out.println("Arrival time "+arrivalhour+":"+arrivalmin+" Days "+days);
  }
}
