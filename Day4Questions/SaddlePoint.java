package Day4Questions;
import java.util.*;
public class SaddlePoint {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int row=sc.nextInt();
    int column=sc.nextInt();
    int grid[][]=new int[row][column];
    for(int i=0;i<row;i++){
      for(int j=0;j<column;j++){
          System.out.println("Enter the value of "+i+" "+j);
          grid[i][j]=sc.nextInt();
      }
    }
    for(int i=0;i<row;i++){
      int id=0;
      int min=Integer.MAX_VALUE;
      for(int j=0;j<column;j++){
        if(grid[i][j]<min){
           id=j;
           min=grid[i][j];
        }
      }
      boolean f=false;
      for(int j=0;j<row;j++){
         if(grid[j][id]>min){
            f=true;
            break;
         }
      }
      if(!f){
         System.out.println("saddle point is "+i+" "+id+"----"+grid[i][id]);
      }
    }
  }
}
