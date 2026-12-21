import java.util.*;
public class Result {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter subject1 marks");
    double subject1=sc.nextDouble();
    System.out.println("Enter subject2 marks");
    double subject2=sc.nextDouble();
    System.out.println("Enter subject3 marks");
    double subject3=sc.nextDouble();
    double total=subject1+subject2+subject3;
    double points=(total/300)*10;
    if(points>=8.5 && subject1>=50.0 && subject2>=50 && subject3>=50.0){
      System.out.println("Score"+" "+points);
      System.out.println("Standing : First Division with Distinction");
    }
    else if(points>=6.0){
      System.out.println("Score"+" "+points);
      System.out.println("Standing : First Devision");
    }
    else if(points>=4.0){
      System.out.println("Score"+" "+points);
      System.out.println("Standing : Pass");
    }
    else{
      System.out.println("Score"+" "+points);
      System.out.println("Standing : Fail");
    }
  }
}
