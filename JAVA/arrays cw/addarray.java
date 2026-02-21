
import java.util.*;

class addarray 
{
    static int a[][];
    static int i;
    static int j;
    static int m;
    static int n;
    static Scanner ob=new Scanner(System.in);

    static void input(int a[][],int m,int n)
    {
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
               a[i][j]=ob.nextInt();
            }
        }
    }
    static void disp(int a[][],int m,int n)
    {
        System.out.println("enter the roll no. and marks");
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
               System.out.print(a[i][j]+"\t");
            }
            System.out.println();
        }
    }

   

    static void find(int a[][],int m,int n)
    {
       int sum=0;
       int  max=a[0][1];
       int roll=a[0][0];

       for(i=0;i<m;i++)
       {
        sum=sum+a[i][j];

        if(a[i][1]>max)
        {
            max=a[i][1];
            roll=a[i][0];
        }
       }   
        System.out.print("\n");
        System.out.print("Highest marks is : "+max + "of roll no."+roll);


    }
    public static void main(String[] args)
    {
       
        System.out.println("number of rows=");
         m=ob.nextInt();

      System.out.println("number of columns=");
        n=ob.nextInt();

        a=new int[m][n];
         input(a,m,n);

         System.out.println("the matrix is=");
         
         disp(a,m,n);

        
         find(a,m,n);
    }


}
