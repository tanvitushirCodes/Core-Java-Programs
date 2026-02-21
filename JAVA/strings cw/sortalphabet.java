
import java.util.*;
class sortalphabet
{
 
    static Scanner ob=new Scanner(System.in);

    static void input(String a[],int n)
    {
    
      for(int i=0;i<n;i++)
      {
            a[i]=ob.next();
      }
    }

     static void sort(String a[],int n)
     {
        String t;
         for(int i=0;i<n-1;i++)
         {
          for(int j=i+1;j<n;j++)
          {
             int x = a[i].compareTo(a[j]); 
             if(x>1)
            {
               t=a[i];
               a[i]=a[j];
               a[j]=t;

            }  
    
        }
     }
    }

     static void disp(String a[],int n)
     {
      for(int i=0;i<n;i++)
      {
      System.out.println(a[i]);
      }
     }


public static void main(String[] args) 
{
  String a[];
  int n;
   System.out.print("enter the number of strings-");
  n=ob.nextInt();

   System.out.println("enter the strings-");

  a= new String[n];

  input(a, n);
  
  sort(a, n);

  System.out.println("The Sorted strings-");
  disp(a, n);

  
}

}
