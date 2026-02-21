

import java.util.*; 

class  Comparison 
{

   static int i=0; 
   static Scanner ob =new Scanner(System.in);

static void input(int x[],int n)
{
  for(i=0;i<n;i++)
  {
    x[i]=ob.nextInt();
  }
}



static void find(int x[],int n)
{
    int i, min,max;
    min=x[0];
    max=x[0];

    for(i=1;i<n;i++)
    {
        if(x[i]>max)
        {
            max=x[i];
        }
        else if(x[i]<min)
        {
            min=x[i];
        }
    }
    System.out.print("Largest is "+ max);
    System.out.print("Smallest is "+min);
}


    public static void main(String Arg[])
    {
        int a[];
        int n;
        System.out.println("Enter the size of array");
        n=ob.nextInt();

        a=new int[n];

        System.out.println("enter numbers to be compared");

        input(a, n);
        find(a, n);
        
}

}

