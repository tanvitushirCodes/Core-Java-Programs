package basics;
import java.util.*;


class Numbers
{

     public static void main(String arg[])
     {
        int a,r;
        int sum=0;

        System.out.print("enter the number:");
        Scanner ob =new Scanner(System.in);

        a=ob.nextInt();

        

        int square=a*a;

        while (square>0)
        {
          r=square%10;
          sum=sum+r;
          square=square/10;
        }
        
        System.out.print("sum="+sum);
        //System.out.print(sum); this will not put the message sum 

        if(sum==a)
        {
            System.out.println("it is a neon no.");;

        }  

     }


}
    
   

