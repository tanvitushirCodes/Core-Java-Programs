import java.util.*;

 class nextaphabet
{
    public static void main(String[] args) 
    {
       int i;
       Scanner ob=new Scanner(System.in);
       String s;
       System.out.print("enter the string:");
       s=ob.nextLine();
       int x=0;

       for(i=0;i<s.length();i++)
       {
           x=s.charAt(i);
           x++;

           if(x==91||x==123) //escii value of z=90 and Z=122
           {
               x=x-26;
           }   
           System.out.print((char)x);  //alphabet at x is given by (char)x 
       }
       
      
    
    }
}
