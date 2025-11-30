import java.util.Scanner;
  public class Activity3{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first city name");
    String s1 = sc.next();
    System.out.println("Enter second city name");
    String s2 = sc.next();
    if(s1.compareTo(s2)<0){
       System.out.println("The cities alphabitical order is :" + s1 + " " + s2);
     }else{
       System.out.println("The cities are in alphabitical order is :" + s2 + " " + s1);
     }
  }
 }

    
  