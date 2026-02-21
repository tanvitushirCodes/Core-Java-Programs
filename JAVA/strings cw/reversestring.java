import java.util.*;
class reversestring 
{
    public static void main(String[] args)
    {
        
        String s="this is computer";
        int k=0;
        s=s+" ";

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==' ')
            {
                for(int j=i-1;j>=k;j--)
                {
                    System.out.print(s.charAt(j));
                }
                System.out.print(" ");
                k=i+1;
            }
        }

    }
}
