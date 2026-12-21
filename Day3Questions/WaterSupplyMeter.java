import java.util.*;
public class WaterSupplyMeter {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    double waterUsage=sc.nextDouble();
    double t=waterUsage;
    double charge=0;
    if(waterUsage>=20){
       charge+=20*15;
       waterUsage-=20;
    }
    if(waterUsage>=30){
      charge+=30*28;
      waterUsage-=30;
    }
    charge+=waterUsage*42;
    double usageCharge=charge;
    if(t<=15){
      charge+=100;
    }
    double levyCharge=0;
    if(t>60){
      levyCharge=charge*0.12;
      charge=charge+charge*0.12;
    }
    System.out.println("Usage Charge--"+" "+usageCharge);
    System.out.println("levy Charge--"+" "+levyCharge);
    System.out.println("total Charge--"+" "+charge);
  }
}
