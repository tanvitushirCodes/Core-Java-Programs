
import java.util.*;
/*class binary 
{
   //decimal code
   public static void main(String arg[])
   {

     System.out.println("enter number to convert into binary code ");
    int a[]=new int[100];
    int n,i=-1;
    Scanner ob=new Scanner(System.in);
    n=ob.nextInt();

   System.out.println("binary code is ");
    while(n>0)
    {
        a[++i]=n%2;
        n=n/2;
    }
    for(;i>=0;i--)
    {
        System.out.println(a[i]);
    }

   } 
} /* */

/*class binary
{
    //HEXADECIMAL CODE CHANGE
   public static void main(String[] args)
{
    
    System.out.println("enter the number to convert to hexdecimal code");

    Scanner ob=new Scanner(System.in);
    int a[]=new int[100];
    int n,i=-1;
    n=ob.nextInt();

    System.out.println("The hexadecimal code is ");

    while(n>0)
    {
       a[++i]=n%16;
       n=n/16;
    }

    for(;i>=0;i--)

    {
        if(a[i]<=9)
            System.out.print(a[i]);
        else
        {
            System.out.println((char)(a[i]+55));
        }

    }

}
}/* */
