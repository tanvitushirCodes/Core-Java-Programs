
import java.util.*;

class currency
{
    Scanner ob =new Scanner(System.in);
    int cash=1000;
    int w,d;
    int balance;
       
    /*void wd ()
    {
        int choice;
        System.out.println("enter the choice 1 and 2:");
        choice=ob.nextInt();
        
      switch(choice)
      {

        case 1:
         {System.out.println("Enter the amount needed to be withdraw");
         w=ob.nextInt();
         balance=cash-w;}


         case 2:
         {System.out.println("Enter the amount needed to be deposit");
         d=ob.nextInt();
         balance=cash+d;}

      }

        System.out.println(balance);

    }
    }/* */

    void wd()
    {
        int w=1;
        int d=2;
        int x;
        System.out.println("Enter the choice: withdraw (1) or deposit (2) ");
        x=ob.nextInt();

        if(x==w)
        {
            System.out.println("Enter the amount to be withdrew");
            w=ob.nextInt();

            if(w>cash)
            {
                System.out.println("Withdraw cannot be possible");
            }
            else
            {
               balance=cash-w;
           
               System.out.println(balance);
            }

        }
    

        if(x==d)
        {
             System.out.println("Enter the amount to be deposit");
             d=ob.nextInt();

             balance=cash+d;
           
             System.out.println(balance);
        }
          
    }

}

class bank
{
    public static void main(String[] args)
    {
        currency C1= new currency();
        C1.wd();
        currency C2= new currency();
        C2.wd();
    }
}
