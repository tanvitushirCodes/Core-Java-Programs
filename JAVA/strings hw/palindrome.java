import java.util.*;

 class palindrome 
{
    public static void main(String[] args) 
    {
       Scanner ob=new Scanner(System.in);
       String s;
       String a=""; // have to initialise

       System.out.print("enter the string to check if its palindrome:"); 
       s=ob.nextLine();

       for(int i=s.length()-1;i>=0;i--) //s.length se ek kaamm hee chalta hain
       {
           a=a+s.charAt(i);
       }
       System.out.println(a);

       if(a.equals(s))
       {
        System.out.print("it is a palindrome");
       }
       else
       {
        System.out.print("it is not a palindrome");
       }
  
}
}