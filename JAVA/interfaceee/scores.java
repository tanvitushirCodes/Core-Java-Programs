package interfaceee;
import java.util.Scanner;

class students

{
    int roll ;
    String name;
    Scanner ob=new Scanner(System.in);
  

    void input()
    {
        System.out.println("Enter the roll no.:");
        roll=ob.nextInt();

        System.out.println("Enter the Name:");
        name=ob.next();

    }

    void disp()
    {
        System.out.println(roll+"\t"+name+"\t");
    }
   

}

class test extends students
{
      int p,c,m;
    void input()
    {
       super.input();
      System.out.println("Enter the marks of physics , chemistry , maths: ");
      p=ob.nextInt();
      c=ob.nextInt();
      m=ob.nextInt();

    }

     void disp()
    {
        super.disp();
        System.out.println(p+"\t"+c+"\t"+m+"\t");
    }  
 
}

interface sports
{
    int score=50;
    void input();
    void disp();
}

class result extends test implements sports
{
    int total;

     public void input()
    {
        super.input();
        total=p+c+m+score;
    }

     public void disp()
    {
       super.disp();
        System.out.println(roll+"\t"+name+"\t"+total);
        
    }
    
}

class scores
{
    public static void main(String[] args)
    {
       Scanner ob=new Scanner (System.in);
       System.out.println("enter the number of students:");
       int n;
       n=ob.nextInt();
       
       result R[];

       R=new result[n];

       for(int i=0;i<n;i++)
       {
          R[i]=new result();
          R[i].input();
       }

          for(int i=0;i<n;i++)
       {
        
          R[i].disp();

       } 

    }
}


