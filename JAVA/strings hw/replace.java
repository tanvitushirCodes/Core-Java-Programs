import java.util.*;

 class replace
{
    public static void main(String[] args) 
{
  String s="This is computer";
  String search="is";
  String replace="was";
  int length=search.length();

  String r;

  for(;;)
  {
    int i=s.indexOf("is");
    if(i==-1)
    {
       break;
    }

    r=s.substring(0, i)+replace;
    r=r+s.substring(i+length);
    s=r;

  }
  
  System.out.println(s);

}
}
