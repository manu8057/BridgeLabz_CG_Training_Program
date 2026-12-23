package Day5Questions;
import java.util.*;
public class ZeroMatrix {
    public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the number of rows");
      int n=sc.nextInt();
      System.out.println("Enter the number of Column");
      int m=sc.nextInt();
      int rows[]=new int[n];
      int column[]=new int[m];
      int arr[][]=new int[n][m];
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.println("Enter the Element at "+i+" "+j);
            arr[i][j]=sc.nextInt();
            if(arr[i][j]==0){
              rows[i]=1;
              column[j]=1;
            }
        }
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
          if(arr[i][j]==0 && rows[i]==1 && column[j]==1){
               for(int s=0;s<m;s++){
                   arr[i][s]=0;
               }
               for(int t=0;t<n;t++){
                   arr[t][j]=0;
               }
          }
        }
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
          System.out.print(arr[i][j]+" ");
        }
        System.out.println();
      }
    }
}
