import java.util.*;

//INHERITANCE 

class Student
{
    static Scanner ob = new Scanner(System.in);
    int roll;
    String name;

    void getdata()
    {
       System.out.println("Enter the name of student");
       name = ob.next();
       System.out.println("Enter the roll no. of student");
       roll = ob.nextInt();
    }
}
class Test extends Student
{
    int P,C,M;

   void getmarks()
   {
    
     System.out.println("Enter the data of P,C,M");
     P = ob.nextInt();
     C = ob.nextInt();
     M = ob.nextInt();

   }
}

class Result extends Test
{
    int total;
    void disp()
    {
       total = P+C+M;
       System.out.println(roll + "\t"+ name+"\t"+P+"\t"+C+"\t"+M+"\t"+total+"\t");
       
    }
}

class inh
{
    public static void main(String[] args) 
    {
        Scanner ob=new Scanner(System.in);
        int n;
        System.out.print("Enter number of the students--");
        n = ob.nextInt();

        Result a[];
        a = new Result [n];

        for(int i=0;i<n;i++)
        {
            a[i] = new Result();
            a[i].getdata();
            a[i].getmarks();

        }
        
         System.out.println("roll\tname\tP\tC\tM\ttotal\t");
       
        for(int i=0;i<n;i++)
        {
       
            a[i].disp();
        }
       
    }
}
