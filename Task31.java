import java.util.Scanner;
   public class Task31{
    public static void main(String [] args){
     Scanner sc = new Scanner(System.in);
     char ch = sc.next().toUpperCase().charAt(0);
     if(!((ch >='0' && ch<='9') || (ch>='A' && ch<='F'))){
        System.out.println("The input is not valid");
         return;
        }
       int decimal;
      if(ch >='0' && ch<='9'){
        decimal = ch- '0';
      }else{
        decimal = ch- 'A' + 10;
      }
      String binary = Integer.toBinaryString(decimal);
     System.out.println("The vaue is: "+ binary);
    }
     
}  