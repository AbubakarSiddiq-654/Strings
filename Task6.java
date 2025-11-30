import java.util.Scanner;
 public class Task6{
   public static void main(String [] args){
   Scanner sc = new Scanner(System.in);
    System.out.println("Enter first string:");
    String str1 = sc.nextLine();
    System.out.println("Enter second string:");
    String str2 = sc.nextLine();
    String temp;
    temp = str1;
    str1 = str2;
    str2 = temp;
   System.out.print("The swaped strings are:" + str1+" " +str2);
   }
}
    