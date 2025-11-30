import java.util.Scanner;
  public class Task2{
    public static void main(String [] args){
     Scanner sc = new Scanner (System.in);
     System.out.print("Enter the number between 0 and 127:");
     int num = sc.nextInt();
     char ch = (char)num;
     System.out.println("The character for the number is:" + ch);
    
       char ch1 = sc.next().charAt(0);
      int num1 = (int) ch1;
     System.out.println("The ASCII number for the letter is :" + num1);
   }
}