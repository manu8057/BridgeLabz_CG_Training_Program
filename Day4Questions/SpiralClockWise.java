import java.util.*;
public class SpiralClockWise{
  public static void main(String args[]){
     Scanner sc=new Scanner(System.in);
     int grid[][]=new int[3][3];
     for(int i=0;i<3;i++){
       for(int j=0;j<3;j++){
         grid[i][j]=sc.nextInt();
       }
     }
     int top=0;
     int left=0;
     int right=2;
     int bottom=2;
     while(top<=bottom && left<=right){
        for(int i=left;i<=right;i++){
          System.out.print(grid[top][i]+" ");
        }
        top++;
        for(int i=top;i<=bottom;i++){
          System.out.println(grid[i][right]);
        }
        right--;
        if(top<=bottom){
          for(int i=right;i>=left;i--){
            System.out.println(grid[bottom][i]+" ");
          }
          bottom--;
        }
        if(left<=right){
          for(int i=bottom;i>=top;i--){
            System.out.println(arr[i][left]+" ");
          }
          left++;
        }
     }
     System.out.print("]");
  }
}
