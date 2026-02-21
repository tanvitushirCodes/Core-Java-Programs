import java.util.*;
 /*class sp 
{

//no. of vowels in a word
    
    public static void main(String[] args) 
    {
        //initialise
      String s;
      Scanner ob=new Scanner(System.in);
      s=ob.nextLine();
      int count=0;

      for(int i=0;i<s.length();i++)
      {
        switch(s.charAt(i))
        {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':

            count++;
            break;
        }
      }
      System.out.println("no. of vowels are "+count);

    }

}/* */

 /*class sp
{

//no. of words in a string 

    public static void main(String[] args)
     {
    Scanner ob=new Scanner(System.in);
    String s;
    s=ob.nextLine();
    int count=1;
    

    for(int i=0;i<s.length();i++)
    {
        if(s.charAt(i)== ' ')

        count++;

    }
    System.out.println("The no. of words are "+count);
}

} /* */

/*class sp
{
    
//M.L.Grover == Madan Lal Grover

    public static void main(String[] args)
    {
        
        String s="Madan Lal Grover";
       
        int i,k=0;


        for(; ;)
        { 
            i=s.indexOf(' ',k);
            if(i==-1)
            {
               break;
            }

            System.out.print(s.charAt(k)+".");

            k=i+1;
        }

        System.out.print(s.substring(k));
    }
}/* */

/*class sp
{

// d,e r,s s,t print consecutive alphabets 

    public static void main(String[] args)
    {
        String s="understand";

        for(int i=0;i<s.length()-1;i++)
        {
           if(s.charAt(i)+1==s.charAt(i+1))
           {
            System.out.print(s.charAt(i)+","+s.charAt(i+1)+"\t");
           }
        }
        
    }
}/* */

