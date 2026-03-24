class Main
 {
  public static void main(String[] args)
   {
    child c=new child();
     c.m1();

   }

 }
abstract class parent
{
  abstract void m1();
}
class child extends parent
{@Override
 void m1()
 {
   System.out.println("hi");
  }
}