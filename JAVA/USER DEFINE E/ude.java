import java.util.*;

class X extends Exception
{
    X(String msg)
    {
        super(msg);
    }
}

class ude 
{
   public static void main(String[] args) 
   {
         int a,b;
         Scanner ob=new Scanner(System.in);
         System.out.println("Enter the values of a and b");
         a=ob.nextInt();
         b=ob.nextInt();

         try
         {
            if(a<b)
            {
                throw new X("a is less than b");

            }

            else
            {
                System.out.println(a/b);
            }
         }

         catch(X e)
         {
            System.out.println(e.getMessage());
         }

         finally
         {
            System.out.println("This is the cocept of division");
         }

   }
}
    
