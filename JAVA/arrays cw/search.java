
import java.util.*;
class search 
{
    static int i;
    static int num;
    
    
    static Scanner ob=new Scanner(System.in);


static void input(int x[],int n)
{
   for(i=0;i<n;i++)
   {
    x[i]=ob.nextInt();
   }
}

static void find(int x[],int n,int num) 
{
    boolean flag=false;
    for(i=0;i<n;i++)
    {
        if(x[i]==num)
        {
            System.out.println("found");
            flag=true;
            break;
        }
    }
    if(!flag)
    {
        System.out.println("not found");
    }
}
public static void main(String[] args)
 {
    int a[];
    int n;
    System.out.println("enter the size of array");
    n=ob.nextInt();
    a=new int[n];
    
 System.out.println("enter the numbers");
input(a, n);
 System.out.println("enter the number to find ");
num=ob.nextInt();
    
    find(a, n,num);

}

}