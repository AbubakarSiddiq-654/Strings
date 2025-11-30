public class Activity4{
  public static void main (String [] args){
   String s1;
   String sentence = "I love java and app development in it";
   System.out.println("sentence =\"" + sentence + "\"");
   System.out.println("The length of the sentence is :" + sentence.length());
   System.out.println("The character at index 16 is :" + sentence.charAt(16));
   System.out.println("The first index of t is  :"+ sentence.indexOf('t'));
   System.out.println("The first index of  is" + sentence.indexOf("of"));
   System.out.println("The substring is :" + sentence.substring(0,6));
   System.out.println("The substring is :" + sentence.substring(7,15));
   s1 = sentence.substring(12,17);
   System.out.println("Replacing t with T" + sentence.replace('t','T'));
 }
}