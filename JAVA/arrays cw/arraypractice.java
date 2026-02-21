
import java.util.*; 
/*class arraypractice 

// THE DOAGONALS ARE 
{
    static int i,j;
    static Scanner ob= new Scanner(System.in);

    static void input(int a[][],int n)
{
        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                a[i][j]=ob.nextInt();
            }
        }
}

    static void disp(int a[][],int n)
{
       
         for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
               System.out.print(a[i][j]+"\t");
            }
          
        System.out.println();
        }
}



     static void find(int a[][],int n)
{
        int sum=0;

        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
               if(i==j || i+j==n-1)
               {
                System.out.println(a[i][j]);// to print diagonal 
                 sum=sum+a[i][j];
               }
            } 

            
        }

        System.out.println("the sum of diagonals are="+sum);

}   

public static void main(String arg[])
{
    int a[][];
    
    int n;

    System.out.println("enter the no. of columns and rows");
    n=ob.nextInt();
   
    System.out.println("enter the matrix");
    a=new int[n][n];
    input(a, n);


    System.out.println("the input matrix is=");
    disp(a, n);

    find(a, n);  

}

}
/* */
/*class arraypractice

// IDENTITY MATRIX
{

    static int i,j;
   
    
    static Scanner ob=new Scanner(System.in);

    static void input(int x[][],int n)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
               x[i][j]=ob.nextInt();
            }
        }
    }
    static void disp(int x[][],int n)
    {
        System.out.println("enter the roll no. and marks");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
               System.out.print(x[i][j]+"\t");
            }
            System.out.println();
        }
    }

        static void find(int x[][],int n)
{
       
          boolean flag=true;
       
           
            for(i=0;i<n;i++)
            {
            for(j=0;j<n;j++)
            {
               if(i==j && x[i][j]==1)
               {
                if(i!=j && x[i][j]==0)
                {
                    flag=true;
                    break;
                }
            
               }
            }
        
        
    }
            if(flag)
            {
                System.out.println("it is a identity matrix");
            }
            else
            {
                System.out.println("it is not a identity matrix");
            }
 

}   


public static void main(String[] args)
 {
    

   
int a[][], n;
System.out.println("enter no. of columns and rows ");
n=ob.nextInt();
a= new int[n][n];

System.out.println(" input matrix=");
input(a, n);
disp(a, n);

System.out.println("to find identity matrix ");
find(a, n);

}
}
/* */
class arraypractice
{
    static int i,j;
    static Scanner ob =new Scanner(System.in);

    static void find()
    {
      int roll,phy,chem,maths,total,percentage,result;
      System.out.println("enter roll no.");
      roll=ob.nextInt();
      phy=ob.nextInt();
      chem=ob.nextInt();
      maths=ob.nextInt();
      
      System.out.print("total marks is");
      total=phy+chem+maths;
      System.out.println(total);

      System.out.print("total percentage is is");
      percentage=(total*100)/300;
      System.out.println(percentage);

      if(total>=40)
      {
        result=1;
      }
      else
      {
        result=0;
      }
    
      System.out.println(result);

    }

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




    static void disp(int a[][],int n, int m)
    {
        for(int i=0;i<n;i++)
        {
            for(j=0;j<m;j++)
            {
                System.out.println(a[i][j]);
            }
        }
    }


    public static void main(String[] args)
    {


        find();
       int a[][],n,m;
      System.out.println("number of rows=");
        n=ob.nextInt();

        System.out.println("number of columns=");
        m=ob.nextInt();

         

        a=new int[n][m];
        

        System.out.println("the matrix is=");
         disp(a,n,m);

        
        
    }



    
}
