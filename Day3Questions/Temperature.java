import java.util.*;
public class Temperature{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    char season=sc.next().charAt(0);
    int temperature=sc.nextInt();
    if(season=='S'){
	        if(temperature>28){
	            System.out.println("Summer");
	            System.out.println("temperature--"+temperature);
	            System.out.println("High Cool");
	        }
	        else if(temperature>=23 && temperature<=28){
	            System.out.println("Summer");
	             System.out.println("temperature--"+temperature);
	            System.out.println("Eco Cool");
	        }
	        else{
	            System.out.println("Summer");
	             System.out.println("temperature--"+temperature);
	            System.out.println("Fan Only");
	        }
	  }
    else{
      if(temperature<16){
           System.out.println("Winter");
	         System.out.println("temperature--"+temperature);
	         System.out.println("High Heat");
      }
      else if(temperature>=16 && temperature<=22){
        System.out.println("Winter");
        System.out.println("temperature--"+temperature);
        System.out.println("Eco heat");
      }
      else{
        System.out.println("Winter");
        System.out.println("temperature--"+temperature);
        System.out.println("Fan Only");
      }
    }
  }
}