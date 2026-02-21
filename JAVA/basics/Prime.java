package basics;
import java.util.*;

class Prime 
{

    public static void main(String arg [])
    {
        int a;
        System.out.print("enter the number:");
        Scanner x =new Scanner(System.in);

        a=x.nextInt();

         boolean flag=true;

        for(int i=2;i<=a/2;i++)
        {
            if(a%i==0)
            {
                flag=false;
                break;
            }
        }
            if(flag)
            {
                System.out.println("prime no.");
            }
            else
            {
                System.out.println("not a prime no.");
            }
          

    }
    
}
