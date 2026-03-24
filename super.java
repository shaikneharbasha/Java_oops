class Main
 {
   public static void main(String[] args)
    {
       child c1=new child();
       c1.m1();
    }
}
 class parent
  {
   parent()
{
}
  void m1()
  {
    System.out.println("parent");
  }
}
class child extends parent
 {
  child()
{
}
 void m1()
 {
  	super.m1();
   System.out.println("child");
 }
}
