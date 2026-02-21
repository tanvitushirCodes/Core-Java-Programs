package homework;
import java.util.*;
class arrays
{
    static Scanner ob=new Scanner(System.in);

    

    static void input(int x[],int n)
    {
        int i;
        for(i=0;i<n;i++)
        {
            x[i]= ob.nextInt(); 
        }
    }

    static void disp(int x[],int n)
    {
        int i;
        for(i=0;i<n;i++)
        {
            System.out.println(x[i]);
        }
    }


     static void check(int x[],int n)
    {
        int i=0;
        int even=0;
        int odd=0;
        for(i=0;i<n;i++)
        {
            if(x[i]%2==0)
        {
            even=even+1;

        }
        else
        {
            odd=odd+1;

        }
        

        }
        System.out.println("no.of even numbers="+even);
        System.out.println("no.of odd numbers="+odd);
        
         
      }

      public static void main(String[] args) 
      {
        int a[];
        int n;
        System.out.println("Enter the size of array");
        n=ob.nextInt();

        a=new int[n];

        System.out.println("enter"+n+"no.s");
        input(a,n);
        System.out.println("The entered array is");
        disp(a, n);
        check(a, n);

      }
         
}
    