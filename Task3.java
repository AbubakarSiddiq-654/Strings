import java.util.Scanner;
  public class Task3{
    public static void main (String [] args){
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number (0 to 15)");
     int num = sc.nextInt();
     if(num <0 || num>15){
       System.out.println("The number enterd is invalid:");
        return;
     }
      if(num>=0 && num<=9){
        System.out.println("The number in Hex Is:"+ num);
      }else if(num>= 10 && num<= 15){
            char ch = (char) ('A' + (num-10));
              System.out.println("The corresponding digit in hex is ;" + ch);
 
      }
   
    }
}