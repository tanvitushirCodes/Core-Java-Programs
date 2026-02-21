import java.util.*;
class abc
{
   String s1,s2;
   
   Scanner ob=new Scanner(System.in);

   void input()
   {
   
    System.out.println("Enter the strings--");
     s1=ob.nextLine();
     s2=ob.nextLine();

   }

    void anagram()
   {
      StringBuffer sb = new StringBuffer(s2);

     if(s1.length()!=s2.length())
     {
      System.out.println("Strings are not anagram");
      return;
     }

      for(int i=0;i<s1.length();i++)
      {
         for(int j=0;j<sb.length();j++)
         {
            if(s1.charAt(i)==sb.charAt(j))
            {
               sb.deleteCharAt(j);
            }
         }
      }
      if(sb.length()==0)
      {
         System.out.println("Strings are anagram");
      }
      else
      {
         System.out.println("Strings are not anagram");
      }
   }

   

public static void main(String arg[])
{
   abc A1 = new abc();
   A1.input();
   A1.anagram();

}
}
