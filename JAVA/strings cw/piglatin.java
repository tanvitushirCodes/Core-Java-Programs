import java.util.*;
class piglatin 
{
   public static void main(String[] args) 
   {
    Scanner ob =new Scanner(System.in);
    System.out.print("enter the word =");
    String s;
    s=ob.nextLine();

    System.out.print("enter the word to be searched=");
    String b;
    b=ob.nextLine();
    
    int i=s.indexOf(b);
    if(i==-1)
    {
        System.out.println("not found");
    }

    int j;

    for( j=0;j<=i;j++)
    {
        if(s.charAt(j)=='a'||s.charAt(j)=='e'||s.charAt(j)=='i'||s.charAt(j)=='o'||s.charAt(j)=='u')
        {
            break;
        }
    }
    if(i==j)
    {
        System.out.println("It is piglatin no.");
    }
    else
    {
        System.out.println("It is not piglatin no.");
    }
   }
}
