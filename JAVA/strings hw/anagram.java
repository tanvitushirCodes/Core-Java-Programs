import java.util.*;

class anagram
{
    public static void main(String[] args) 
    {
        // String s1="silent";
        // StringBuffer sb=new StringBuffer ("listen");

        Scanner ob=new Scanner(System.in);

        System.out.println("Enter the strings:");
        
        String s1;
        s1=ob.next();

        String s2;
        s2=ob.next();

        StringBuffer sb=new StringBuffer(s2);
        
        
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
                System.out.println("It is an anagram");
            }
            else
            {
                System.out.println("It is not an anagram");
            }

        
    }
}
