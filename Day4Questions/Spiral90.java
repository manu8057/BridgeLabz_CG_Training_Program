import java.util.*;
public class Spiral90 {
    public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the value of rows  ");
         int row=sc.nextInt();
         System.out.println("Enter the value of column");
         int column=sc.nextInt();
         int grid[][]=new int[row][column];
         for(int i=0;i<row;i++){
          for(int j=0;j<column;j++){
              System.out.println("Enter the Value of "+i+" "+j);
              grid[i][j]=sc.nextInt();
          }
         }
         for(int i=0;i<row;i++){
          for(int j=i+1;j<column;j++){
              int tem=grid[i][j];
              grid[i][j]=grid[j][i];
              grid[j][i]=tem;
          }
         }
         for(int i=0;i<row;i++){
             int left=0;
             int right=column-1;
             while(left<right){
                int tem=grid[i][left];
                grid[i][left]=grid[i][right];
                grid[i][right]=tem;
                left++;
                right--;
             }
         }
         for(int i=0;i<row;i++){
           for(int j=0;j<column;j++){
            System.out.print(grid[i][j]+" ");
           }
           System.out.println();
         }
    }
}
