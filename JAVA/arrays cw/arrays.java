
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


    static int sumeven(int x[],int n)
    {
        int i,se =0;
        
        for(i=0;i<n;i++)
        {
           if(i%2==0)
           {
              se=se+x[i];
           }
           
           
          
        }
        return se;
    }

        static int sumodd(int x[],int n)
        {
            int i,so=0;

            for(i=0;i<n;i++)
        {
           if(i%2!=0)
           {
              so=so+x[i];
           }
            

        }
        
        return so;
    

    }

    public static void main(String arg[])
    {
        int a[];
        int n;
        System.out.println("Enter the size of array");
        n=ob.nextInt();

        a=new int[n];

        System.out.println("enter"+n+"no.s");
        input(a,n);
        System.out.println("Display all the numbers");
        disp(a,n);

        int c= sumeven(a,n);
        System.out.println("Addition of even nos="+c);
         int d= sumodd(a,n);
         System.out.print("Addition of odd nos="+d);


    }

    
}
