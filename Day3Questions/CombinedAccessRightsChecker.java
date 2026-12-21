import java.util.*;
public class CombinedAccessRightsChecker  {
  public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      int number=sc.nextInt();
      boolean view=false;
      boolean edit=false;
      boolean delete=false;
      if((number&1)!=0){
        view=true;
      }
      if((number&2)!=0){
        edit=true;
      }
      if((number&4)!=0){
         delete=true;
      }
      if(view){
        System.out.println("View--"+"YES");
      }
      else{
         System.out.println("View--"+"NO");
      }
      if(edit){
        System.out.println("Edit--"+"YES");
      }
      else{
        System.out.println("Edit--"+"NO");
      }
      if(delete){
        System.out.println("Delete--"+"YES");
      }
      else{
        System.out.println("Delete--"+"No");
      }
  }
}
