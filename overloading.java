class Main
{
   public static void main(String[] args)
     {
        Parent p=new Parent();
         p.m1();
         p.m1(10,20);
         p.m1(10,"nehar");
         p.m1("hello",28);
      }
}
 class Parent
{
  void m1()
   {
      System.out.println("method overloading");
    }
   void m1(int a,int b)
     {
       System.out.println("a="+a+"b="+b);
      }
   void m1(int a,String b)
   {
       System.out.println("a="+a+"b="+b);
      }
      
   void m1(String a,int b)
   {
       System.out.println("a="+a+"b="+b);
      }
}


    