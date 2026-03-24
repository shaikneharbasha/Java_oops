class Main
 {
  public static void main(String[] args)
   {
    x c=new x();
     c.homeLoan();
     c.bikeLoan();

   }

 }
abstract class parent
{
      void bikeLoan()
   {
      System.out.println("parent_bikeloan");
    }
  abstract void homeLoan();
}
abstract class child extends parent
{
  abstract void homeLoan();
}
class x extends child
{
 void homeLoan()
 {
   System.out.println("x_homeloan");
 }
}
