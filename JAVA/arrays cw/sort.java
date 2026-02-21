import java.util.*;
class sort
{
    //sort the unsorted array
    
    static Scanner ob=new Scanner(System.in);
     static int a[];
     static int n;
     static int i=0;
     static int m=0;
    
    static void input()
    {
        for(i=0;i<n;i++)
        {
           a[i]=ob.nextInt();
        }
       
    }


    static void compare ()
    {
       
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]>a[j])
                {
                   int t=a[i];
                    a[i]=a[j];
                    a[j]=t;
                }
            }
        }

    }

    static void disp()
    {
         for(int i=0;i<n;i++)
         {
             System.out.println(a[i]);
         }
           
    }


    public static void main(String[] args) 
    {
        System.out.print("enter the size of array::");
        n=ob.nextInt();

        System.out.println("enter the array to sort::");
        a= new int[n];

        input();

        compare();
        
        System.out.println(" The sorted array is::");
        disp();


    }


}
