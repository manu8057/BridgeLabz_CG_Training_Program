import java.util.*;
public class CoinChange {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int rupees=sc.nextInt();
    int ticketfee=sc.nextInt();
    int change=rupees-ticketfee;
    int changeowned=change;
    int fivehundred=0;
    int twohundred=0;
    int onehundred=0;
    int fifty=0;
    int ten=0;
    int two=0;
    int one=0;
    if(change>=500){
      int c=(change/500);
      fivehundred+=c;
      change-=500*c;
    }
    if(change>=200){
      int c=(change/200);
      twohundred+=c;
      change-=200*c;
    }
    if(change>=100){
      int c=(change/100);
      onehundred+=c;
      change-=100*c;
    }
    if(change>=50){
      int c=(change/50);
      fifty+=c;
      change-=50*c;
    }
    if(change>=10){
      int c=(change/10);
      ten+=c;
      change-=10*c;
    }
    if(change>=2){
      int c=(change/2);
      two+=c;
      change-=2*c;
    }
    if(change>=1){
      int c=(change/1);
      one+=c;
      change-=1*c;
    }
    System.out.println("Change owned--"+changeowned);
    System.out.println("fivehundred--"+fivehundred);
    System.out.println("twohundred--"+twohundred);
    System.out.println("onehundred--"+onehundred);
    System.out.println("fifty--"+fifty);
    System.out.println("ten--"+ten);
    System.out.println("two--"+two);
    System.out.println("One--"+one);
  }
}
