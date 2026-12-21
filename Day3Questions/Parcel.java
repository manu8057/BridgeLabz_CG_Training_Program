import java.util.*;
public class Parcel {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    boolean fragile=sc.nextBoolean();
    boolean perishable=sc.nextBoolean();
    boolean express=sc.nextBoolean();
    int distance=sc.nextInt();
    int score=0;
    if(fragile){
      score+=40;
    }
    if(perishable){
      score+=50;
    }
    if(express){
      score+=30;
    }
    if(distance>200){
      score+=20;
    }
    if(score>=80){
      System.out.println("Score --"+score);
      System.out.println("Tier-1 Urgent");
    }
    else if(score>=40 && score<=79){
      System.out.println("Score --"+score);
      System.out.println("Tier-2 Fast");
    }
    else{
      System.out.println("Score --"+score);
      System.out.println("Tier-3 Standard");
    }
  }
}
