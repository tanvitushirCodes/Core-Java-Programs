import java.util.*;
class vowelss 
{

   //no. of vowels in n no. of string 
   
       static Scanner ob=new Scanner(System.in);
       static int vowel=0;

    static void input(String a[],int n)
    {
    
      for(int i=0;i<n;i++)
      {
            a[i]=ob.next();
      }
    }

     static void sort(String a[],int n)
     {
    
    
         for(int i=0;i<n;i++)
        {
          for(int j=0;j<a[i].length();j++)
          {
            if( a[i].charAt(j)=='a'|| a[i].charAt(j)=='e'||a[i].charAt(j)=='i'||a[i].charAt(j)=='o'||a[i].charAt(j)=='u')
            {
                 vowel++;
            }
          }
       
        System.out.println(a[i]+"="+vowel);
        vowel=0;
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
   
  System.out.println();
  sort(a, n);


    }

}

