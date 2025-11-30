import java.util.Scanner;
 public class Task7{
    public static void main( String[] args){
      Scanner sc= new Scanner(System.in);
       System.out.println("Enter the string :");
       String str = sc.nextLine();
       int firstIndex  = str.indexOf('f');
       int lastIndex = str.lastIndexOf('f');
      if(firstIndex == -1){
  
      }else if(firstIndex == lastIndex){
        System.out.println(firstIndex);
      }else{
        System.out.println(firstIndex + " " + lastIndex);
      }      
    }
} 
       