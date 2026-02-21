import java.util.*;

class Y extends Exception
{
     Y(String msg)
     {
        super(msg);
     }
}

class b
{
    public static void main(String[] args)
    {
        float a,b;
        Scanner ob=new Scanner(System.in);
        System.out.println("Enter the values of a and b");
        a=ob.nextFloat();
        b=ob.nextFloat();

        if(a/b<0.05)
        {
            try
            {
                throw new Y("The number is very small");
            }

            catch(Y e)
            {
                System.out.println(e.getMessage());
            }
        }

        else
        {
            System.out.println(a/b);
        }
        

    }
}
