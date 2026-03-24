class Main
 {
  public static void main(String[] args)
   {
    x c=new x();
     c.homeLoan();

   }

 }
abstract class parent
{
  parent()
    {
      System.out.println("parentconstructor");
     }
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
    super.bikeLoan();
 void homeLoan()
 {
   System.out.println("x_homeloan");
 }
}
