package overloading;
public

//Constructor overloading

/*  class volume 
  {
     volume(int x) 
   {
    System.out.println("The volume of cube is="+(x*x*x));
   }

   volume(int x,int y,int z)
   {
    System.out.println("The volume of cuboid is="+(x*y*z));
   }

   volume(float x ,float y)
   {
      System.out.println("The volume of cylinder is="+(2*3.14*x*y));
   }


   public static void main(String[] args)
   {
        volume  A1=new volume (4);
        volume  A2=new volume (3, 05,07);
        volume  A3=new volume (5.2f,7.5f); //float
   }
}/* */

 class volume 

 //function overloading

  {
     void input (int x) 
   {
    System.out.println("The volume of cube is="+(x*x*x));
   }

   void input (int x,int y,int z)
   {
    System.out.println("The volume of cuboid is="+(x*y*z));
   }

   void input (float x ,float y)
   {
      System.out.println("The volume of cylinder is="+(2*3.14*x*y));
   }


   public static void main(String[] args)
   {
        volume  A1=new volume ();

        A1.input(4);
        A1.input(3, 5, 7);
        A1.input(5.2f,7.5f);
      
   }
}
