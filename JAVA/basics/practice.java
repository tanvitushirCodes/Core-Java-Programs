package basics;

import java.util.*;
class Practice 
{

    int basic,hra,da,conv,total;
    String name;
    Scanner ob=new Scanner(System.in);
    
    void input()
    {
        System.out.println("enter the name and basic ");
        name=ob.next();
        basic=ob.nextInt();
    }

    void details()
    {
        hra=(basic*50)/100;
        da=(basic*30)/100;
        conv=(basic*20)/100;

        total=basic+hra+da+conv;
    }

    void disp()
    {

      System.out.println(name+"\t"+basic+"\t"+hra+"\t"+da+"\t"+conv+"\t"+total);
      
    }

    public static void main(String arg [])
    {

        
        
      Practice n1= new Practice();
      n1.input();
      n1.details();
      

      Practice n2= new Practice();
      n2.input();
      n2.details();
      System.out.println("_______________________________________________________________________________");
      System.out.println("name\tbasic\thra\tda\tconv\ttotal");
      System.out.println("_______________________________________________________________________________");
      n1.disp();
      n2.disp();
      System.out.println("\n\n");
    System.out.println("_______________________________________________________________________________");
      
    }
}
