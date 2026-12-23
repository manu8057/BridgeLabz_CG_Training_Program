import java.util.*;
public class Pascal {
   public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
          int el=1;
          for(int j=0;j<=i;j+=1){
               System.out.print(el+" ");
               el=el*(i-j)/(j+1);
          }
          System.out.println();
        }
   }
}
