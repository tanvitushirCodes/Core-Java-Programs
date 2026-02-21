package interfaceee;
import java.util.Scanner;

class student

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

}

class test extends student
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

 
}

interface sports
{
    int score=50;
    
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
        System.out.println("Total is p+c+m+sports="+total);
        
    }
    
}


class score 
{
    public static void main(String[] args)
    {
       result R1=new result();

       R1.input();
       R1.disp();

    }
}
