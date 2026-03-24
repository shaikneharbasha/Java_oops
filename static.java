class Main
{
   public static void main(String[] args)
    {
      Child c=new Child();
        c.m1();
    }
}
 class Parent
{
    static void m1()
    {
       System.out.println("parent");
     }
}
class Child extends Parent
 {
   void m1()
     {
         System.out.println("child");
      }
}
  