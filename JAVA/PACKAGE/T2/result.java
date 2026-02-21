package T2;

// classes are non derived 

import T1.test;

public class result 
{
    test t1=new test();
    int r;

   public void getresult()
    {

       
        t1.getinfo();
        t1.getmarks();


        r=t1.p+t1.c+t1.m;

        System.out.println("The result is:");
        System.out.println(r);
    }
}
