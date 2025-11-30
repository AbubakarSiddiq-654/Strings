import java.util.*;
  public class Task5{
    public static void main(String [] args){
     Scanner sc = new Scanner (System.in);
     System.out.println("Enter the word:");
     String  word = sc.nextLine();
    // char ch = word.charAt(0);
   //  System.out.println(ch);
       String word= word.lastIndexOf(word);
     //if(word.charAt(0) == word.lastIndexOf('m')){
       // System.out.println("Yes");
      //}else{
        System.out.println(word);

   }
}
