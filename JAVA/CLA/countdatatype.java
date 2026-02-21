package CLA;
public 
class countdatatype
 {
     public static void main(String[] args) 
    { 
         int cv=0;
         int ci=0;
        
       
      for(int i=0;i<args.length;i++)
        {
            try
            {
              int a=Integer.parseInt(args[i]);
             cv++;
            }
            catch(NumberFormatException e)
            {
               System.out.println(args[i]);
                ci++; 
            }       
             
        }
       
        System.out.println("No. of valid characters:"+cv ); 
        System.out.println("No. of invalid characters:"+ci ); 
    }
}
